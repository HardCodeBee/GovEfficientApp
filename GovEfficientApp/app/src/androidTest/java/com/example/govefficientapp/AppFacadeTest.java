package com.example.govefficientapp;

import android.content.Context;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.ChatHistoryDAO.ChatResponse;
import com.example.govefficientapp.Model.MaintenanceReportDAO.*;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Service.*;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Constructor;
import java.util.*;

import static org.junit.Assert.*;

public class AppFacadeTest {




    private static User newUser(int id) {
        User u = new User();
        u.setUserId(id);
        return u;
    }


    private static MaintenanceReport newReport(int id) {
        MaintenanceReport r = new MaintenanceReport();
        r.setReportId(id);
        return r;
    }


    private static AppFacade newFacade(CitizenService ctz,
                                       WorkerService  wkr,
                                       CoordinatorService cor,
                                       SearchService  srh,
                                       GeneralService gen,
                                       ChatService    chat) throws Exception {
        Constructor<AppFacade> ctor =
                AppFacade.class.getDeclaredConstructor(
                        CitizenService.class, WorkerService.class,
                        CoordinatorService.class, SearchService.class,
                        GeneralService.class, ChatService.class, Context.class);
        ctor.setAccessible(true);
        return ctor.newInstance(
                ctz, wkr, cor, srh, gen, chat, /* android ctx */ null);
    }


    private static final class StubCoordinatorService extends CoordinatorService {
        Assignment lastCreated;
        int lastAssignReportId;
        Assignment lastAssigned;
        boolean assignWorkReturn = true;
        int lastApproveId = -1;
        int lastRejectId  = -1;

        List<MaintenanceReport> submitted = new ArrayList<>();
        List<MaintenanceReport> approved  = new ArrayList<>();
        List<MaintenanceReport> working   = new ArrayList<>();
        List<MaintenanceReport> finished  = new ArrayList<>();
        List<User> workers                = new ArrayList<>();

        StubCoordinatorService() { super(null, null, null, null); }

        @Override public Assignment createAssignment(ArrayList<Integer> w, String i,int r,int c){
            lastCreated = new Assignment();
            lastCreated.setAssignmentId(88);
            return lastCreated;
        }
        @Override public boolean assignWorkToWorkers(int rpt, Assignment a){
            lastAssignReportId = rpt; lastAssigned = a; return assignWorkReturn;
        }
        @Override public boolean approveReport(int id){ lastApproveId = id; return true; }
        @Override public boolean rejectReport(int id){ lastRejectId = id; return true; }

        @Override public List<MaintenanceReport> getAllSubmittedReports(){ return submitted; }
        @Override public List<MaintenanceReport> getAllApprovedReports(){ return approved; }
        @Override public List<MaintenanceReport> getAllWorkingReports(){ return working; }
        @Override public List<MaintenanceReport> GetAllFinishedReports(){ return finished; }
        @Override public List<User> getAllWorker(){ return workers; }
    }

    private static final class StubWorkerService extends WorkerService {
        int lastMarkAssignId, lastMarkReportId, lastMarkWorkerId;
        List<Assignment> onGoing  = new ArrayList<>();
        List<Assignment> finished = new ArrayList<>();
        StubWorkerService(){ super(null,null,null); }

        @Override public boolean markAssignmentAsDone(int a,int r,int w){
            lastMarkAssignId=a; lastMarkReportId=r; lastMarkWorkerId=w; return true;
        }
        @Override public List<Assignment> getOngoingAssignmentsByWorker(int w){ return onGoing; }
        @Override public List<Assignment> getFinishedAssignments(int w){ return finished; }
    }

    private static final class StubCitizenService extends CitizenService {
        MaintenanceReport lastCreated, lastSubmitted;
        StubCitizenService(){ super(null); }
        @Override public MaintenanceReport createAReport(User u,IssueType t,String d,double la,double lo){
            lastCreated = newReport(55); return lastCreated;
        }
        @Override public boolean submitReport(MaintenanceReport r){
            lastSubmitted = r; return true;
        }
        @Override public List<MaintenanceReport> getAllSubmittedReports(int id){ return List.of(lastCreated); }
    }

    private static final class StubGeneralService extends GeneralService {
        List<MaintenanceReport> ongoing = new ArrayList<>();
        User curUser;
        List<User> allUsers = new ArrayList<>();
        Map<Integer,User>   userById = new HashMap<>();
        Map<Integer,Assignment> asnById = new HashMap<>();
        Map<Integer,MaintenanceReport> rptById = new HashMap<>();

        StubGeneralService(){ super(null,null,null,null); }
        @Override public List<MaintenanceReport> getAllOngoingReport(){ return ongoing; }
        @Override public void setCurrentLoginUser(User u){ curUser=u; }
        @Override public User getCurrentLoginUser(){ return curUser; }
        @Override public List<User> getAllUser(){ return allUsers; }
        @Override public User gerUserById(int id){ return userById.get(id); }
        @Override public Assignment gerAssignmentById(int id){ return asnById.get(id); }
        @Override public MaintenanceReport gerReportById(int id){ return rptById.get(id); }
    }

    private static final class StubChatService extends ChatService {
        StubChatService(){ super(null,"TEST"); }
        ArrayList<Integer> ids = new ArrayList<>(List.of(2));
        ArrayList<String>  hist = new ArrayList<>(List.of("hi"));
        @Override public ChatResponse newAsk(String p){ return new ChatResponse("ans",1); }
        @Override public ChatResponse ask(int id,String p){ return new ChatResponse("ans2",id); }
        @Override public ArrayList<Integer> getAllSessionId(){ return ids; }
        @Override public ArrayList<String> getChatHistoryBySessionId(int id){ return hist; }
    }

    private static final class StubSearchService extends SearchService {
        static String lastQuery;
        StubSearchService(){ super(new SearchEngine(new HashMap<>())); }
        public static List<MaintenanceReport> searchReports(String q){
            lastQuery = q; return List.of(newReport(77));
        }
    }


    private StubCitizenService ctz;
    private StubWorkerService  wkr;
    private StubCoordinatorService cor;
    private StubSearchService  srh;
    private StubGeneralService gen;
    private StubChatService    chat;
    private AppFacade facade;

    @Before
    public void init() throws Exception {
        ctz  = new StubCitizenService();
        wkr  = new StubWorkerService();
        cor  = new StubCoordinatorService();
        srh  = new StubSearchService();
        gen  = new StubGeneralService();
        chat = new StubChatService();

        facade = newFacade(ctz,wkr,cor,srh,gen,chat);
        AppFacade.setInstance(facade);
    }


    @Test
    public void coordinatorAssignWork_flow() {
        User coordinator = newUser(1);
        MaintenanceReport rpt = newReport(10);
        User worker = newUser(3);

        boolean ok = facade.coordinatorAssignWorkToWorks(
                coordinator, rpt, List.of(worker), "do it");

        assertTrue(ok);

        assertEquals(10, cor.lastAssignReportId);
        assertEquals(cor.lastCreated, cor.lastAssigned);
        assertEquals(88, rpt.getAssignmentId());
    }

    @Test
    public void citizenSubmitReport_generatesIdAndPersists() {
        User citizen = newUser(4);
        int id = facade.citizenSubmitReport(
                citizen, IssueType.ROAD_DAMAGE, "desc", 0, 0);

        assertEquals(55, id);
        assertSame(ctz.lastCreated, ctz.lastSubmitted);
    }

    @Test
    public void workerMarkAssignment_delegates() {
        Assignment a = new Assignment();
        a.setAssignmentId(5);
        MaintenanceReport rpt = newReport(99);
        a.setReport(rpt);
        User worker = newUser(7);

        facade.workerMarkAssignmentAsDone(worker, a);

        assertEquals(5, wkr.lastMarkAssignId);
        assertEquals(99, wkr.lastMarkReportId);
        assertEquals(7, wkr.lastMarkWorkerId);
    }


    @Test
    public void chatApis_proxyCorrectly() {
        ChatResponse r1 = facade.askFromNewChat("hi?");
        ChatResponse r2 = facade.askFromExistChat(2,"again");

        assertEquals("ans",  r1.getAnswer());
        assertEquals(1,      r1.getSessionId());
        assertEquals("ans2", r2.getAnswer());
        assertEquals(2,      r2.getSessionId());
    }

    @Test
    public void general_gettersAndSetters() {
        User me = newUser(99);
        gen.allUsers.add(me);
        gen.userById.put(99, me);

        facade.setCurrentLoginUser(me);
        assertSame(me, facade.getCurrentLoginUser());
        assertSame(me, facade.getAllUsers().get(0));
        assertSame(me, facade.gerUserById(99));
    }
}

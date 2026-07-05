package com.example.govefficientapp;


import org.junit.Test;
import static org.junit.Assert.*;

import com.example.govefficientapp.Model.DataRepository;

@org.junit.runner.RunWith(androidx.test.ext.junit.runners.AndroidJUnit4.class)
public class DataRepositoryTest {

    @Test
    public void testSingleton_returnsSameInstance() {
        android.content.Context context =
                androidx.test.platform.app.InstrumentationRegistry
                        .getInstrumentation()
                        .getTargetContext();

        DataRepository inst1 = DataRepository.getInstance(context);
        DataRepository inst2 = DataRepository.getInstance(context);

        assertNotNull("Instance should not be null", inst1);
        assertSame("getInstance() should always return the same object",
                inst1, inst2);
    }

    @Test
    public void testDataStreamToggle() {
        android.content.Context context =
                androidx.test.platform.app.InstrumentationRegistry
                        .getInstrumentation()
                        .getTargetContext();

        DataRepository repo = DataRepository.getInstance(context);
        // turn off
        repo.setDataStream(false);
        assertFalse("Expected dataStream=false after setDataStream(false)",
                repo.isDataStream());
        // turn on
        repo.setDataStream(true);
        assertTrue("Expected dataStream=true after setDataStream(true)",
                repo.isDataStream());
    }

    @Test
    public void testGettersNotNullAndIdempotent() {
        android.content.Context context =
                androidx.test.platform.app.InstrumentationRegistry
                        .getInstrumentation()
                        .getTargetContext();

        DataRepository repo = DataRepository.getInstance(context);

        // DAOs
        assertNotNull(repo.getAssignmentDAO());
        assertSame(repo.getAssignmentDAO(), repo.getAssignmentDAO());

        assertNotNull(repo.getUserDAO());
        assertSame(repo.getUserDAO(), repo.getUserDAOInterface());

        assertNotNull(repo.getMaintenanceReportDAOInterface());
        assertSame(repo.getMaintenanceReportDAOInterface(),
                repo.getMaintenanceReportDAOInterface());

        // Services
        assertNotNull(repo.getCoordinatorService());
        assertSame(repo.getCoordinatorService(),
                repo.getCoordinatorService());

        assertNotNull(repo.getWorkerService());
        assertSame(repo.getWorkerService(), repo.getWorkerService());

        assertNotNull(repo.getCitizenService());
        assertSame(repo.getCitizenService(), repo.getCitizenService());

        assertNotNull(repo.getSearchService());
        assertSame(repo.getSearchService(), repo.getSearchService());

        assertNotNull(repo.getGeneralService());
        assertSame(repo.getGeneralService(), repo.getGeneralService());

        assertNotNull(repo.getChatService());
        assertSame(repo.getChatService(), repo.getChatService());

        // Data stream manager
        assertNotNull(repo.getDataStreamManager());
        assertSame(repo.getDataStreamManager(), repo.getDataStreamManager());

        // static search engine
        assertNotNull(DataRepository.getSearchEngine());
        assertSame(DataRepository.getSearchEngine(),
                DataRepository.getSearchEngine());
    }
}

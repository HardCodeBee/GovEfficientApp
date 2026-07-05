# [G15 - It Takes Five] Report

## Table of Contents

1. [Team Members and Roles](#team-members-and-roles)
2. [Summary of Individual Contributions](#summary-of-individual-contributions)
3. [Application Description](#application-description)
4. [Application UML](#application-uml)
5. [Application Design and Decisions](#application-design-and-decisions)
6. [Summary of Known Errors and Bugs](#summary-of-known-errors-and-bugs)
7. [Testing Summary](#testing-summary)
8. [Implemented Features](#implemented-features)
9. [Team Meetings](#team-meetings)
10. [Conflict Resolution Protocol](#conflict-resolution-protocol)

## Administrative

- Three accounts for markers' access are usable on the app's APK:
   - Username: comp2100@anu.edu.au	Password: comp2100 (`Citizen` Role in APP)
   - Username: comp6442@anu.edu.au	Password: comp6442 (`Coordinator` Role in APP)
   - Username: comp3100@anu.edu.au	Password: 123456 (`Worker` Role in APP)
- The data stream switch on the login screen is meant to be for debug use. When testing process related features, it could be turn off.
- Our APP is tested on Android 13 (API 33), Android 14 (API 34) and Android 15 (API 35) with default setting of small phone, medium phone. We also tested it with our own phone. Our APP can work on all those platforms.

## Team Members and Roles
The key area(s) of responsibilities for each member

| UID      |     Name     |                                  Role |
|:---------|:-------------|:--------------------------------------|
| u7877905 | Howard Zhang | Front-end for Citizen & Worker        |
| u7891346 | Remon CHENG  | Front-end for Coordinator             |
| u7837178 | Ruimin Ba    | Front-end for GPS, graphical reports  |
| u7830488 | Shengjie Liu | Back-end for search engine build      |
| u7804863 | Boliang Liu  | Back-end & architecture design        |

## Summary of Individual Contributions

1. **UID1, Remon Cheng**  I have 18% contribution, as follows: <br>
    - **Code Contribution in the final App**
      - Feature [UXUI][UIFeedback] - related class:
        - [CoordinatorDashboardReportsTop.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/CoordinatorDashboardReportsTop.java?ref_type=heads)
        - [CoordinatorDashboardSearch.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/CoordinatorDashboardSearch.java?ref_type=heads)
        - [CoordinatorActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/CoordinatorActivity.java?ref_type=heads)
      - Feature [UXUI][LoadShowData][Process][Process-Vis][Process-Interact] - related class:
        - [ReportDetailView.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/ReportDetailView.java?ref_type=heads)
        - [ReportsList.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/ReportsList.java?ref_type=heads)
      - Other component for feature [UXUI] - related class:
        - [MultiSelectPopupMenu.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/MultiSelectPopupMenu.java?ref_type=heads)
        - [ProgressTracker.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/ProgressTracker.java?ref_type=heads) *(Note: this class is debugged by AI tools)*
        - [CardReportAdapterCoordinator.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/CardReportAdapterCoordinator.java?ref_type=heads)
        - [CoordinatorDataViewModel.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Coordinator/CoordinatorDataViewModel.java?ref_type=heads)
      <br><br>

    - **Code and App Design** 
      - ***UI Design***
        - Designed the initial UI prototype. 
        - Designed the UI for coordinator.
        - Contributed in UX design and [Process][Process-Interact] feature design.    <br><br>

    - **Others**:
      - Video editing
      - Report reviewing and editing <br><br>

2. **u7877905, Howard Zhang**  I have 18% contribution, as follows: <br>
    - **Code Contribution in the final App**
      - Feature [UXUI][UIFeedBack][AI] - related class: 
        - [AIActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java) 
        - [Message.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/Message.java) 
        - [MessageAdapter.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/MessageAdapter.java)
      - Feature [UXUI][LoadShowData][Process][Process-Vis][Process-Interact] - related class: 
        - [CitizenActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CitizenActivity.java)
        - [CreateANewReport.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CreateANewReport.java)
        - [Detail.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/Detail.java) 
        - [DetailOfWorker.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/DetailOfWorker.java)
        - [InstructionOfWorker.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/InstructionOfWorker.java)
        - [ViewCompletedAssignments.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/ViewCompletedAssignments.java)
        - [WorkerActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/WorkerActivity.java) <br><br>

  - **Code and App Design** 
    - ***UI Design***
      - Designed the UI of Worker, Citizen and AI 
      - Contributed in UX design and [Process][Process-Interact] feature design.<br><br>

  - **Others**:
    - Voice actor for our video <br><br>
    

3. **UID7804863, Boliang Liu**  I have 28% contribution, as follows: <br>
    - **Code Contribution in the final App**

      - Feature [DataFiles][LoadShowData][Process][Process-Vis][Process-Interact] - Related classes:  
        - [DataRepository.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/DataRepository.java)
        - [Assignment.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/Assignment.java)
        - [AssignmentDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAO.java)
        - [AssignmentDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAOInterface.java)
        - [AssignmentStatus.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentStatus.java)
        - [IssueType.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/IssueType.java)
        - [MaintenanceReport.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReport.java)
        - [MaintenanceReportDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAO.java)
        - [MaintenanceReportDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAOInterface.java)
        - [ReportStatus.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/ReportStatus.java)
        - [User.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/User.java)
        - [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserDAO.java)
        - [UserDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserDAOInterface.java)
        - [UserRole.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserRole.java)
        - [CitizenService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/CitizenService.java)
        - [CoordinatorService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/CoordinatorService.java)
        - [GeneralService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/GeneralService.java)
        - [SearchService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/SearchService.java)
        - [WorkerService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/WorkerService.java)
        - [AppFacade.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Facade/AppFacade.java)
      - Feature [DataFiles][LoadShowData][Process][Process-Vis][Process-Interact] - Related classes:  
        - [DataRepository.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/DataRepository.java)
        - [Assignment.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/Assignment.java)
        - [AssignmentDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAO.java)
        - [AssignmentDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAOInterface.java)
        - [AssignmentStatus.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentStatus.java)
        - [IssueType.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/IssueType.java)
        - [MaintenanceReport.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReport.java)
        - [MaintenanceReportDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAO.java)
        - [MaintenanceReportDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAOInterface.java)
        - [ReportStatus.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/ReportStatus.java)
        - [User.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/User.java)
        - [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserDAO.java)
        - [UserDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserDAOInterface.java)
        - [UserRole.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserRole.java)
        - [CitizenService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/CitizenService.java)
        - [CoordinatorService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/CoordinatorService.java)
        - [GeneralService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/GeneralService.java)
        - [SearchService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/SearchService.java)
        - [WorkerService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/WorkerService.java)
        - [AppFacade.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Facade/AppFacade.java)

      - Feature [Surprise] - Related classes:  
        - [ChatService.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service/ChatService.java)
        - [ChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/ChatEngine.java)
        - [ChatEngineFactory.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/ChatEngineFactory.java)
        - [GeminiChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/providers/GeminiChatEngine.java)
        - [HumanChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/providers/HumanChatEngine.java)
        - [LlamaChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/providers/LlamaChatEngine.java)
        - [OpenAIChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/providers/OpenAIChatEngine.java)
        - [ChatHistoryDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatHistoryDAO/ChatHistoryDAO.java)
        - [ChatHistoryDAOInterface.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatHistoryDAO/ChatHistoryDAOInterface.java)
        - [ChatResponse.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatHistoryDAO/ChatResponse.java)  

      - Feature [Login] - Related class:  
        - [HashUtils.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Utils/HashUtils.java)

      - Feature [DataStream] - Related class:  
        - [DataStreamManager.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Utils/DataStreamManager.java)

  - **Code and App Design** 
    - Design patterns: Factory, Facade, DAO, singleton
    - Data Strucute: LinkedHashSet and HashMap

4. **UID7830488, Shengjie Liu**  I have 18% contribution, as follows: <br>
    - **Code Contribution in the final App**
      - Feature [Search] - related class: 
        - [SearchEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchEngine.java)
        - [RBTreeMap.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Utils/RBTreeMap.java),
        - [SearchTokenizer.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java)
        - [SearchParser.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchParser.java)

    - **Code and App Design** 
      - desin patterns : 
      - Facade Design Pattern: AppFacade’s `searchReports(date, issueType, latitude, longitude)` method encapsulates query string construction and delegates to `SearchService` (which handles date, type, and geospatial indexes), hiding index complexity, decoupling clients, and centralizing access.
      - data structures: 
      - RBTreeMap 
        -related class: [RBTreeMap.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Utils/RBTreeMap.java)
      - Set, List, Enum Type
      <br><br>

    - **Others**: (only if significant and significantly different from an "average contribution") 
      -  <br><br>

5. **UID7837178, Ruimin Ba**  I have 18% contribution, as follows: <br>
    - **Code Contribution in the final App**
      - Feature [Login] - related class: 
        - [LoginActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/LoginActivity.java), 
      - Feature [Data-GPS] - related class:
        - [ReportMapActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/ReportMapActivity.java)
        - [LocationPickerActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/LocationPickerActivity.java?ref_type=heads)
      
      - Feature [Data-Graphical] - related class:
        - [FinishedReportsChartsActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/FinishedReportsChartsActivity)
        - [ongoingChartsActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/ongoingChartsActivity.java)
      <br><br>

    - **Code and App Design** 
      - ***Design Patterns***
        - Singleton pattern: MapLibre.getInstance(this) to ensure the SDK is initialized exactly once(LocationPickerActivity)

        - Observer pattern: mapView.getMapAsync(...) to wait for the map to be ready. Related class:  [ReportMapActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/ReportMapActivity.java)

      - ***UI Design***
        - Full-screen MapView: Serves as the primary interaction surface for location picking and display the locatios of the reports. Related class: [LocationPickerActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/LocationPickerActivity.java?ref_type=heads), [ReportMapActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/ReportMapActivity.java)

        - Charts: used to display the status of ongoing and finished reports. Related class: [FinishedReportsChartsActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/FinishedReportsChartsActivity), [ongoingChartsActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/ongoingChartsActivity.java) <br><br>
      - ***Tools***
        - MapLibre Android SDK
        - Mapbox GeoJSON
        - MPAndroidChart 

    - **Others**: 
      - Slides preparation, report writing
      - JSON files<br><br>


## Application Description

GoEfficientApp is a mobile app that streamlines public infrastructure maintenance workflows for three user roles:

  - Citizen – report issues (with GPS helped location upload), track processing status uploaded by itself

  - Coordinator – review all reports, approve or reject report, assign approved report to workers, issue instructions

  - Worker – view personal assignments, submit completion

Goal: shorten the loop from citizen report to problem resolution, improving transparency and efficiency.



### Problem Statement

Cities face delays and inefficiencies in addressing public infrastructure issues due to fragmented reporting channels, lack of transparency, and poor coordination between citizens, coordinators, and workers. Our APP aims to streamline the reporting, approval, assignment, and resolution workflow, providing a unified platform that ensures faster issue resolution, better communication, and clear status tracking for all stakeholders.


### Application Use Cases and/or Examples

Target Users: City maintenance (workers) and administration (coordinators) teams, citizens

Citizens use the app to report public infrastructure issues, attach description, and track progress. Coordinators manage incoming reports, filter and approve them, and assign workers. Workers view assigned tasks, carry them out, and submit completion evidence.

Example Scenario 1: A citizen notices a broken streetlight, submits a report through the app, and tracks the approval status.

Example Scenario 2: A coordinator logs in, sees a submitted report about streetlight. He/she approves the relevant report, then assigns two workers to fix it.

Example Scenario 3: Workers see their assigned tasks on the dashboard, complete the repair, and mark the task as done.

Example Scenario 4: A coordinator sees a submitted report about a broken road without a valid location specified (e.g., in the ocean), so he/she rejected this report. 

<hr> 

### Application UML

![UML_graph](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/raw/main/items/UML_svg-0.svg)
 <br>


<hr>


<hr>

## Code Design and Decisions

### Data Structures

1. Red_Black Tree

    * Objective: Support range queries—map latitude / longitude to report lists and iterate efficiently over a key interval.
    * Code Locations: 
      * [RBTreeMap.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Utils/RBTreeMap.java)，Usage: [SearchEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchEngine.java#L36-39)
    * Reasons:

      * Self‑balancing red‑black tree guarantees O(log n) insert, search, and in‑order traversal.
      * Maintains sorted keys, allowing sequential extraction of every node whose key lies in [min, max], which is ideal for geographic windowing.
      * A HashMap cannot keep keys ordered, and an ArrayList + sorting would push a query up to O(n log n); the tree offers a predictable middle ground


2. HashMap

    * Objective: Constant-time (≈ O (1)) lookup, insertion, and deletion by key.
    * Code Locations: 
      * [SearchEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchEngine.java#L18-19)
      * [AssignmentDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAO.java#L34) – `assignmentMap`, outer map of `assignmentsForEachWorker`;
      * [ChatHistoryDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatHistoryDAO/ChatHistoryDAO.java#L14) – `db`;
      * [MaintenanceReportDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAO.java#L29-57) – `maintenanceReportMap`, `maintenanceReportHistoryMap`, `reportForEachUser`;

    * Reasons:
      *  IDs (assignment, session, report, user) are primary keys throughout the DAOs, so a hash table gives the fastest possible keyed access with negligible overhead when ordering isn’t required.


3. LinkedHashSet

    * Objective: Maintain a *set* of unique IDs **and** remember the order they were inserted (useful for FIFO dashboards and chronological lists).
    * Code Locations:
      * [AssignmentDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAO.java#L40)
      * [MaintenanceReportDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAO.java#L39-52)
    * Reasons:
      Provides O(1) membership tests, prevents duplicates, and preserves predictable iteration order. Unlike `HashSet`, which makes no guarantees about iteration order, `LinkedHashSet` maintains the order in which elements were inserted. This is especially important if the `frontend` expects a stable and consistent sequence—without it, using `HashSet` would require additional sorting logic to ensure order consistency across two different calls (or even the same call after a mutation)



### Design Patterns

1. Singleton Pattern

   * Objective: Centralize and abstract all service- and DAO-initialization into two singletons—AppFacade for a unified business-API and DataRepository for thread-safe DAO/service instantiation.

   * Code Locations: 
     * [AppFacade.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Facade/AppFacade.java#L82-107)
     * [DataRepository.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/DataRepository.java#L110-126)
   * Reasons: 
      * A Singleton `DataRepository` provides thread-safe, lazy initialization of all DAOs and services, ensuring a single   source of truth and consistent lifecycle management.
      * A Singleton `facade` Enables easy dependency injection for frontend modules (as well as unit-test mocks).

2. Facade Pattern

   * Objective: Simplify complex subsystem interactions behind a unified interface.
   * Code Locations: [AppFacade](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Facade/AppFacade.java)
   * Reasons:

     * Reduce coupling between UI and backend services.
     * Expose limited public methods.
     * Hide DAO and service complexity from the UI layer.

3. DAO Pattern

    * Objective: Abstract data access logic from core business logic.
    * Code Locations: 
      * [UserDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/UserDAO/UserDAO.java)
      * [MaintenanceReportDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/MaintenanceReportDAO/MaintenanceReportDAO.java)
      * [AssignmentDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/AssignmentDAO/AssignmentDAO.java)
      * [ChatHistoryDAO.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatHistoryDAO/ChatHistoryDAO.java)
    * Reasons:
      * Encapsulates data persistence details, hiding DataBase logic from other code
      * Centralizes data management and error handling for all entities
      * Promotes clear separation of concerns between layers

4. Factory Pattern

    * Objective: Centralize creation of ChatEngine instances by identifier, shielding clients from concrete implementation details.
    * Code Locations: 
      * [ChatEngineFactory.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/ChatEngineFactory.java)
      * [HumanChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/providers/HumanChatEngine.java)
      * [OpenAIChatEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/ChatEngine/providers/OpenAIChatEngine.java) 
    * Reasons:
      * Decouples consumers from concrete engine classes, relying only on the ChatEngine interface
      * Simplifies adding new engines (or test stubs) without modifying client code

5. MVC Design Pattern (Not cover in this course)
   * Objective: Decouple data, presentation, and control logic into Model, View, and Controller layers for clearer structure and modularity.
    * Code Locations: 
       * Java packages Model, 
       * [Service](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Service) (acts as Controller), 
       * [View](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/)
       * [AppFacade](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Facade/AppFacade.java) (serves as a central controller).
   * Reasons:
      * Separates business rules (Model) from UI rendering (View) and request‐handling (Controller), reducing interdependencies
      * Enables parallel development: backend, UI, and control flows can be worked on independently
      * Improves maintainability and scalability by isolating changes to the appropriate layer
      * Integrates seamlessly with the Facade pattern. AppFacade centralizes controller logic and coordinates between View and Model layers


### Parser

Grammar:

```
<query>      ::= <ws><clause><ws>

<clause>     ::= <date-clause>
               | <issuetype-clause>
               | <latitude-clause>
               | <longitude-clause>

<date-clause>      ::= "date" <ws> "=" <ws> <date-value>
<issuetype-clause> ::= "issuetype" <ws> "=" <ws> <IDENT>
<latitude-clause>  ::= "latitude" <ws> "=" <ws> <number>
<longitude-clause> ::= "longitude" <ws> "=" <ws> <number>

<date-value> ::= <year>               ，
               | <full-date>          

<full-date>  ::= <year> "-" <month> "-" <day>

<year>       ::= <digit><digit><digit><digit>
<month>      ::= <digit> | <digit><digit>
<day>        ::= <digit> | <digit><digit>

<number>     ::= [ "-" ] <digit> ( <digit> )*

<IDENT>      ::= <letter> ( <letter> | <digit> | "_" )*

<ws>         ::= ( " " | "\t" | "\r" | "\n" )* 

<digit>      ::= "0" | "1" | "2" | "3" | "4" | "5" | "6" | "7" | "8" | "9"
<letter>     ::= "A" | … | "Z" | "a" | … | "z"

```

#### Advantages:

  * All clauses use a simple field=value form, which maps directly to one of the back-end indexes: the date index, the type index, or the latitude/longitude red-black-tree indexes.
  * Easy to extend: each clause has exactly one fixed keyword and one value; to add a new field, simply insert a new rule into the grammar and update the parser accordingly.
  * Whitespace is handled liberally: spaces (or tabs/newlines) are allowed around key parts, so you don’t have to align them exactly.
  * Dates can be written in two ways—“year-only” or “full date”—and both identifiers (<IDENT>) and numbers (<number>) follow strict matching rules.

#### Tokenizers and Parsers:

* Where: [SearchEngine.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchEngine.java)
* How:
  * Tokenizer: The [next()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L32-105) method scans once to produce the next Token, while [current()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L28) and [hasNext()]((https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L29)) are exposed to the parser for consumption.
    1. [skipSpace()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L108-112) automatically skips all whitespace characters.
    2. Uses methods [matchesIgnoreCase()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L115-123) to identify the four field keywords (date, issuetype, latitude, longitude), emitting an ISSUE_KEYWORD token and ignoring case.
    3. The = character is recognized as an EQUALS token.Sequences beginning with - followed by digits, or alphanumeric/underscore sequences, are recognized as WORD tokens
    4. [looksLikeDate()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L120-136) checks for the YYYY[-M[-D]] pattern; scanDateEnd() then extracts the complete date string in one go, producing a DATE token.
  * Parser: Holds a SearchTokenizer tokenizer and uses a [parse()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchParser.java#L79-152) loop to read all tokens, assembling them into a Query object according to the BNF rules.
    * 1.A [switch (field)](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchParser.java#L103-135) handles the date, issuetype, latitude, and longitude clauses, immediately erroring on duplicates.
    * 2.If only a 4-digit year is provided, it’s treated as January 1 of that year with a yearOnly flag; otherwise [normalizeDate()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchParser.java#L167-176) pads month/day before parsing with LocalDate.parse
* Advantages:
  * Tokenizer:
    * Performs a single pass over the input string, with time complexity O(n).
    * Focuses solely on tokenization, resulting in a clear, well-structured design.
    * Highly extensible: to support a new keyword, simply add a branch in [next()](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java#L38-105).
  * Parsers:
    * The BNF grammar is intuitive, and using a switch statement keeps the branching logic clean.
    * Easy to extend: to add a new query field, simply add a case in the switch

### Map and dynamic graphical report
1. Ongoing Reports ([ongoingChartsActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/ongoingChartsActivity.java))
    - Bar Chart
      - Meaning: X-axis lists current statuses, Y-axis shows the count of reports in each status.
      - Purpose: Quickly highlights which workflow stages have the largest backlog of in-progress reports, so operations teams can target bottlenecks. 

    - Pie Chart
      - Meaning: Each slice represents the proportion of ongoing reports in a given status
      - Purpose: Provides a direct view of the relative distribution across statuses

    - Line Chart
      - Meaning: Time series of report counts per status, X-axis is sample timestamps, Y-axis is count. Multiple lines track statuses.
      - Purpose: Shows trends over time, enabling identification of periods when processing slows or surges.
    
2. Finished Reports ([FinishedReportsChartsActivity.class](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Map/FinishedReportsChartsActivity))
    - Bar Chart
      - Meaning: X-axis shows months, Y-axis the number of REJECTED vs DONE reports each month.
      - Purpose: Compares absolute counts of successful vs. rejected work per month, revealing patterns in delivery volume and rework.

    - Line Chart
      - Meaning: X-axis is month; Y-axis is percentage of that month’s finished reports in each category. Two lines plot these percentages over time.
      - Purpose: Tracks quality trends—rising DONE% or falling REJECTED% signals process improvements, while the opposite flags emerging issues.

    - Pie Chart
      - Meaning: Overall proportions of all finished reports classified as REJECTED vs DONE.
      - Purpose: Summarizes cumulative success vs failure rates, giving leadership a clear KPI snapshot.

3. Map Features
    - Uses a local MBTiles file + custom style JSON for fast, offline base-map rendering.
    - Constrains the camera to Canberra’s bounding box to keep interactions in the valid area

### AI Chat View

1. AI ([AIActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java), [Message.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/Message.java), [MessageAdapter.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/MessageAdapter.java))
    - Dual Message View ([RecyclerView](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java) + [Adapter](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/MessageAdapter.java))
      - Shows user and AI messages in different styles (right vs. left).
      - Improves clarity and user experience in chat display.
    - [Send Button + Input Field](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java#L61-76)
      - Lets users type and send messages.
      - On send, user message is shown instantly, then AI response is fetched.
    - Background AI Processing ([ExecutorService](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java#L44-45))
      - Runs AI reply in the background to avoid freezing the UI.
      - Ensures smooth and responsive interaction.
    - Message Model ([Message.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/Message.java))
      - Stores content and sender type (isFromUser).
      - Keeps data structure simple and clean.

### Citizen View and Worker View

1. Citizen ([CitizenActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CitizenActivity.java), [CreateANewReport.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CreateANewReport.java), [Detail.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/Detail.java) )
  - Report List with Live Refresh ([CitizenActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CitizenActivity.java))
    - Displays user's submitted maintenance reports as cards.
    - Auto-refreshes every 10 seconds to show updates in real time.
    - Purpose: Keeps citizens informed about report progress without needing manual reload.
  - Create Report ([CreateANewReport.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CreateANewReport.java))
    - Users select issue type, write a description, and enter or pick a location using GPS.
    - Spinner + location picker enhances data input convenience.
    - Purpose: Simplifies and streamlines the reporting process for users.
  - Status Viewer ([Dialog with Progress Balls](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CitizenActivity.java#L246-309))
    - Shows report status (SUBMITTED → DONE) using colored indicators.
    - Purpose: Gives users visual feedback on report progress in a clear and friendly way.
  - Report Detail View ([Detail.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/Detail.java) )
    - Shows full details of a selected report, including coordinates and time.
    - Purpose: Allows users to review what they submitted.
  - AI Assistant Button
    - Launches chat interface ([AIActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java)) to provide interactive help.
    - Purpose: Adds intelligent support option for users needing guidance.
2. Worker (`WorkerActivity`, `DetailOfWorker`, `InstructionOfWorker`, `ViewCompletedAssignments`)
  - Ongoing Assignment List (WorkerActivity)
    - Displays active assignments with buttons for details, instructions, and mark as done.
    - Auto-refreshes every 10 seconds to show latest work status.
    - Purpose: Keeps workers up to date with current responsibilities.
  - Mark Assignment as Done (Confirmation Dialog)
    - Lets workers confirm completion before updating status.
    - Purpose: Prevents accidental task completion, ensuring accountability.
  - Instruction Viewer (InstructionOfWorker)
    - Shows coordinator ID, instructions, and assignment time.
    - Purpose: Gives workers clear task guidance straight from coordinators.
  - Report Detail View (DetailOfWorker)
    - Shows report info (issue type, description, location, time).
    - Purpose: Helps workers understand the context of each task.
  - Completed Assignments (ViewCompletedAssignments)
    - Shows finished tasks with options to review both instructions and details.
    - Purpose: Allows workers to verify what they’ve completed and retain history access.
  - AI Assistant Button
    - Launches [AIActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java) for interactive help or assistance.
    - Purpose: Offers smart support to workers when needed.

### Coordinator View
1. ViewModel & Fragments
  - Reason: a coordinator may need to retrieve thousands of reports at the same time. If we use Activities, we need to retrieve all data every time we switch to another screen, and this is a heavy load. 
  - Solution: To make data transitions more flexible, we use Fragments and ViewModel instead of using Activity. 
    - All facade fuction is held in the CoordinatorActivity to avoid passing contex and other uneccesary information from Activity to Fragments or ViewModel. 
    - ViewModel refresh reports lists cache every 30 seconds, and post it into LiveData lists. Also, a method is provided in Activity to refresh the cache manually.
    - Fragments can retrieve reports to show from ViewModel. Intent is used to pass arguments that indicates what to show. Fragments can observe LiveData lists to refresh when cache is refreshed.
2. Navigator & Fragments
  - Reason: coordinators have high privilege, and they can do many different operations. This makes the navigation through different screen complex. Also, some screen are similar and components should be reused.
  - Solution: Using Fragments instead of Activities for easier reuse. Using Navigator to manage the navigation. Using modular custom components for easier reuse.

### Other Design Decisions

* Chose local JSON persistence over Firebase to eliminate network dependency during demos.
* Used Handler and Runnable pattern for periodic UI updates instead of heavier scheduled executors.
* Applied RecyclerView and LiveData to ensure responsive, real-time list updates in UI.
* Integrated GitHub Actions and Jacoco for CI/CD and coverage tracking.
* Created UML diagrams using PlantUML for clarity and maintainability.
<br>
<hr>


## Implemented Features

*Below is a catalog of every feature we’ve completed, grouped by category and annotated with feature-IDs, code locations, and implementation notes.*

---

### Basic Features

1. **\[LogIn]**
   The app supports user-login with two preconfigured accounts (no sign-up).
   >   **Implementation:**
   > * `AppFacade.login(username, password)` calls `UserDAO.authenticateUser()` against a hard-coded map containing:
   >
   >   * `comp2100@anu.edu.au / comp2100`
   >   * `comp6442@anu.edu.au / comp6442`
   > * On success returns a `User` model; on failure throws `AuthenticationException`.


2. **\[DataFiles]**
   Load a structured JSON dataset of ≥2,500 “maintenance reports.”

   >   **Data file:**
   > * `app/src/main/assets/data/maintenance_reports.json` (2,500+ entries)
   >   **Implementation:**
   > * On startup, `DataRepository.loadDataset()` uses Gson to parse the JSON into `List<MaintenanceReport>`.
 

3. **\[LoadShowData]**
   Automatically display all loaded reports in a RecyclerView upon login.

   >   **Implementation:**
   > * `ReportListActivity` calls `getAllReports()`, binds each `MaintenanceReport` to a card in a RecyclerView adapter.
   >   **Rationale:**
   >   Fulfills the easy “load and display” requirement.

4. **\[DataStream]**
   Simulate live data feeds that push new reports and assignments at intervals.
   >   **Implementation:**
   > * A `ScheduledExecutorService` in `DataStreamManager` invokes the two generators every 10–30 seconds.
   > * New items are emitted via listener callbacks; the UI calls `adapter.notifyItemInserted()`.
   >   **Rationale:**
   >   Satisfies the medium-difficulty simulation requirement.

5. **\[Search]**
   Full-text search over report data via a custom tokenizer & parser.

   >   **Implementation:**
   > * Input like `type:pothole date>2025-01-01` is split into tokens, parsed into predicates, and applied against the in-memory list.
   >   **Rationale:**
   >   Implements the medium-difficulty formal-grammar search requirement.

6. **\[UXUI]**
   > For different user roles, we implemented different sets of UI to ensure each role can interact with reports in designed ways. This includes:
   > * Coordinator: view all reports by their status, assign task (can specify instruction) from a report to workers, reject unreasonable reports, search in all reports, view statistics.
   > * Users: submit new reports (can select a position on visual map to retrieve and save location information), view reports status, view submitted reports.
   > * Workers: view assigned tasks, view instructions for assigned tasks, mark assigned tasks as done, view historical tasks.
7. **\[UIFeedback]**
   > Login actions: notification for invalid login information and empty password input.
   > Search: notification for illegal arguments input.
   > Work assign (coordinator function): notification when no worker is selected to assign work.
 
---

### Custom Features
#### Greater Data Usage, Handling and Sophistication

1. **\[Data-GPS]**
     > utilizes GPS information based on location data
     > initializes an offline MapLibre map constrained to Canberra, listens for user taps to capture latitude/longitude
     > displays the picked coordinates in UI fields and returns them to the calling activity upon confirmation.
2. **\[Data-Graphical]**
     > `ongoingChartsActivity` fetches live report data every few seconds to update bar, pie, and line charts; `FinishedReportsChartsActivity` loads all finished reports at once to show monthly trends.  
     > Uses MPAndroidChart to display **BarChart** (status counts), **PieChart** (status distribution), and **LineChart** (status trends over time).  
     > Charts include status-color mapping, formatted X-axis labels, descriptive legends, zooming/sliding support, and polished layout for effective graphical reporting.

#### Creating Processes
1. **\[Process]**
     > Implements a three-step resolution workflow: **Submit(Citizen) → Review(Coordinator) → Assign(Coordinator) → Complete(Worker)**.
     > Each role has its own responsibility in the whole process. When A
2. **\[Process-Vis]**
     > Both citizen and coordinator can see graphical progress indicator. For citizens, they can click the status button on each report cards to see the indicator. For coordinators they can see the progress graph when viewing the detail of reports.
3. **\[Process-Interact]**
     > For three roles, they can interact with the process in different ways: 
     > * Citizens can submit new reports, and view reports they submitted to track the progress.
     > * Coordinator is responsible for reviewing the submitted reports and assign works to workers to fix the problem. Coordinators can reject and approve a report, and assign task to workers as well as issue instruction for them. They can also see statistics and historical reports to help with administration.
     > * Worker is responsible for fixing the problem by assignment from coordinator. Workers can see their assignments, instruction for assignments, and mark them as done.
     >
     > These interactions design allows a report to be well processed.



### Surprise Feature

*Instructions:*

-1- **How the LLM module will be modular and replaceable?**
* We use `Factory Pattern` to ensures all ChatEngine creations are centralized: clients simply ask for an engine by name, so swapping in a new provider requires no code changes in business logic.

* This architecture is `modular`: each engine implementation lives in its own class, so adding or updating providers doesn’t affect other parts of the system.

* It’s `replaceable`: any class implementing ChatEngine (AI, human, or test stub) can be chosen at runtime (just call `Appfacade.switchChatModel(modelName)`), letting the application effortlessly switch behaviors for testing, fallback, or future integrations.


-2-**Chosen licence: MIT**

The MIT Licence offers the simplest, most permissive terms—perfect for a Android app that calls external LLM APIs and processes public reports. It's comvenient and safe.

   * Minimal legal overhead. 
      * Only the copyright notice need to be kept, so the compliance is easy for small teams and government partners.
   * Seamless library use. 
      * SDKs from some famous company like OpenAI, Anthropic, Hugging Face, etc. are MIT/Apache; MIT can avoid any copyleft conflicts.
   * Flexible downstream reuse. 
      * Councils can integrate the code into closed systems yet still contribute fixes upstream.
   * Clear data separation. 
      * The licence only governs *code*; we can impose stricter privacy terms on user data and chat logs.

-3 **Ethical concern: data‑privacy leakage to third‑party LLM providers**

The report from citizen can contain personally information like names, addresses, photos,that are forwarded to an external API . Once these private information transmitted, that content may be **retained for model improvement**, even **exposed to staff outside** council control, or **subpoenaed**. 

**`IEEE Code of Ethics I.1` obliges engineers to “hold paramount the safety, health, and welfare of the public,”** which encompasses protecting their data from unintended disclosure. 
**`I.5`** further requires avoidance of “improper conduct” and transparency about risks. 

Therefore we must 
   - (a) minimise data sharing through on‑device redaction or edge models, 
  - (b) obtain informed user consent that clearly states retention practices, and 
  - (c) negotiate or enforce a strict data‑processing agreement with the LLM vendor that guarantees deletion and prohibits secondary use. 


 

<br> <hr>


## Testing Summary

*[What features have you tested? What is your testing coverage?]*
*Please provide details (see rubrics) including some screenshots of your testing summary, showing the achieved testing coverage. Feel free to provide further details on your tests.*

1. Tests for Tokenizer
  - Code: [SearchTokenizerTest.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/androidTest/java/com/example/govefficientapp/SearchTokenizerTest.java) for the [SearchTokenizer.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/main/java/com/example/govefficientapp/Model/SearchEngine/SearchTokenizer.java)
  - *Number of test cases: 11 *
  - *Code coverage: 95% *
  - *Types of tests created and descriptions: 
    * 1.Whitespace + mixed‑case keyword – Verifies skipping of leading whitespace and case‑insensitive keyword
    * 2.issuetype mixed case – Confirms another keyword is also matched regardless of case.
    * 3.Multiple date formats – Exercises all supported calendar‑date patterns.
    * 4.Standalone negative number - Checks correct tokenisation of a standalone negative numeric value.
    * 5.Negative number followed by letters – Ensures a negative numeric prefix is separated from a following alphabetic
    * 6.Identifier starting with underscore – Tests parsing of identifiers that begin with an underscore.
    * 7.Digits‑only, not a date - Validates treatment of a purely numeric token that is not interpreted as a date.
    * 8.Composite query string - Runs a complete multi‑clause query to cover seamless token transitions through to end‑of‑input.
    * 9.Whitespace‑only input - Asserts that whitespace‑only input immediately yields end‑of‑file with no further tokens.
    * 10.Illegal character - Triggers the exception for an unsupported non‑alphanumeric symbol.
    * 11.Lone hyphen in word - Triggers the exception for an isolated hyphen embedded in text.
2. Test for AI chat, Citizen and Worker
    - Code:- [AIActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/AIActivity.java), [Message.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/Message.java), [MessageAdapter.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/AI/MessageAdapter.java), [CitizenActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CitizenActivity.java), [CreateANewReport.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/CreateANewReport.java), [Detail.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/7620d623de83d3fd586b135be1dbcf1a5a7908c2/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Citizen/Detail.java) , [DetailOfWorker.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/DetailOfWorker.java), [InstructionOfWorker.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/InstructionOfWorker.java), [ViewCompletedAssignments.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/ViewCompletedAssignments.java), [WorkerActivity.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/690ed86a423c0a76d97d85c6e7a44830c5aee708/GovEfficientApp/app/src/main/java/com/example/govefficientapp/View/Worker/WorkerActivity.java)
    - *Number of test cases: 18 *
    - *Code coverage: 80% *
    - *Types of tests created and descriptions: 
      - 1.AIActivityTest: 
        - UI Display: Checks if chat input, send button, and message list are visible.
        - User Input: Verifies user messages appear after sending.
        - AI Response: Confirms AI replies without error.
      - 2.CitizenActivityTest:
        - Navigation: Tests buttons for creating reports and opening AI chat.
        - UI Feedback: Checks if “no report” message is shown when no data.
        - Setup: Uses mock user and fake report for consistent test state.
      - 3.CreateANewReportTest:
        - UI Visibility: Confirms all form inputs and buttons are visible.
        - Validation: Ensures form submission fails when fields are empty.
        - Submission Flow: Tests successful submission with valid input.
      - 4.DetailTest:
        - Intent Data Display: Verifies that report details passed via Intent are correctly shown in the UI.
      - 5.DetailOfWorkerTest:
        - Intent Data Display: Checks that issue details from Intent are shown correctly.
        - UI Interaction: Verifies back button is visible and responsive.
      - 6.InstructionOfWorkerTest:
        - Intent Data Display: Checks instruction text, coordinator ID, and assigned time.
        - UI Interaction: Verifies return button is visible and responsive.
      - 7.ViewCompletedAssignmentTest:
        - Setup & Data Flow: Simulates full assignment lifecycle from submission to completion.
        - UI Check: Confirms return button is shown on completed assignments screen.
      - 8.WorkerActivity:
        - UI Visibility: Checks if report container, AI button, and navigation buttons are visible.
        - Navigation: Tests that buttons correctly open AI and completed assignments screens. 
       



3. Tests for Parser
  - Code: [SearchParserTest.java](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/androidTest/java/com/example/govefficientapp/SearchParserTest.java)
  - *Number of test cases: 12
  - *Code coverage: 100%*
  - *Types of tests created and descriptions:
    - 1. testParseDateOnly – Checks a full date=YYYY‑M‑D clause parses into the exact LocalDate with yearOnly=false.
    - 2.testParseYearOnly – Ensures a bare date=YYYY becomes 1 Jan YYYY and flips yearOnly=true.
    - 3.testInvalidFullDateHandled – Confirms an impossible date (month 13) is rejected and leaves yearOnly unchanged.
    - 4.testParseWhitespaceClauses – Verifies the parser tolerates arbitrary whitespace around tokens while still reading latitude and date
    - 5.testParseNegativeLongitude – Ensures signed negative values in longitude parse correctly.
    - 6.testCaseInsensitiveIssueType – Checks issuetype names match irrespective of letter case.
    - 7.testSkipUnknownWordWithoutEquals – Guarantees unknown words lacking “=” are safely ignored with no side effects.
    - 8.testMissingEqualsThrows – Asserts a field missing the “=” delimiter triggers IllegalArgumentException.
    - 9.testDuplicateIssueTypeThrows – Verifies repeated issuetype clauses cause an exception.
    - 10.testDuplicateLatitudeThrows – Verifies repeated latitude clauses cause an exception.
    - 11.testDuplicateLongitudeThrows – Verifies repeated longitude clauses cause an exception.
    - 12.testParseYearOnlyWithOtherFields – Checks a year‑only date parses alongside other fields and still sets yearOnly=true.

4. Tests for SearchEngine
  - Code: [SearchEngineTest](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/GovEfficientApp/app/src/androidTest/java/com/example/govefficientapp/SearchEngineTest.java)
  - *Number of test cases: 13 
  - *Code coverage: 100%
  - *Types of tests created and descriptions: ...*
    -1.testSearchByExactDate – Validates that a query specifying a complete calendar date returns only records matching that date.
    -2.testSearchByDate – Checks that a single‑date query correctly retrieves every record whose timestamp equals the specified value
    -3.testSearchByFinancialYear2024 – Confirms that a year‑only date query returns all records whose dates fall within that year.
    -4.testSearchByIssueType – Ensures that filtering by a single issue‑type criterion yields records tagged with that issue type alone.  
    -5.testSearchByLatitudeRange – Verifies that the latitude filter returns records located within the default geographic tolerance band around the target latitude.
    -6.testSearchByLatitudeLowerBound – Checks that a different latitude value narrows the results to locations inside its corresponding band.
    -7.testSearchByLongitudeRange – Ensures that longitude filtering operates analogously, returning records within the tolerance band for the specified longitude.
    -8.testEmptyQueryReturnsAll – Confirms that an empty query does not filter and therefore returns the complete record set.
    -9.testNoMatchReturnsEmpty – Validates that a query whose criteria match no indexed record produces an empty result.
    10.testCombinedDateAndIssueType – Checks that combining a date and an issue‑type criterion yields only records satisfying both constraints simultaneously.
    -11.testCombinedLatitudeAndIssueType – Ensures that latitude and issue‑type criteria together intersect correctly to limit results.
    -12.testCombinedIssueTypeAndLongitude – Verifies that issue‑type and longitude filters intersect properly for combined queries.
    -13.testUpdateSearchTreeAddsReport – Confirms that when the search tree is updated with a new record, subsequent queries reflect the addition.
      

     

5. Tests for ChatEngine Infrastructure (Factory + Providers)
  - Code: [ChatEngineFactoryTest.java](), [HumanChatEngineTest.java](), [OpenAIChatEngineTest.java]() for the [ChatEngineFactory.java]() and provider implementations
  - *Number of test cases: 7*
  - *Code coverage: ~100% of ChatEngineFactory, 100% of HumanChatEngine, ~85% of OpenAIChatEngine*
  - *Types of tests created and descriptions:*

| Test Method                          | Description                                                                 |
|-------------------------------------|-----------------------------------------------------------------------------|
| `testOfOpenAIUpperCase()`           | Verifies that `"OPENAI"` input returns an instance of `OpenAIChatEngine`.  |
| `testOfOpenAILowerCase()`           | Ensures lowercase `"openai"` also resolves to `OpenAIChatEngine`.          |
| `testOfHumanUpperCase()`            | Confirms `"HUMAN"` string maps to `HumanChatEngine`.                       |
| `testOfHumanLowerCase()`            | Verifies lowercase `"human"` resolves correctly via factory logic.         |
| `testOfUnknownThrows()`             | Asserts that unknown engine ID `"foo"` throws `IllegalArgumentException`.  |
| `testReplyReturnsNull()`            | Checks that `HumanChatEngine.reply()` returns `null` by default.           |
| `testReplyNotNullOrEmpty()`         | Validates that `OpenAIChatEngine.reply()` returns a non-empty response.    |

---
6. Tests for AssignmentDAO and Assignment Model Logic
  - Code: [AssignmentDAOTest.java](), [AssignmentStatusTest.java](), [AssignmentTest.java]()  
  - *Number of test cases: 16*
  - *Code coverage: 100% for DAO logic and status enum; ~95% for Assignment model methods*
  - *Types of tests created and descriptions:*

| Test Method                                      | Description                                                                 |
|--------------------------------------------------|-----------------------------------------------------------------------------|
| `testCreateAssignment()`                         | Verifies correct field population (ID, workers, instruction) during assignment creation. |
| `testAddNewAndGetById()`                         | Adds an assignment and retrieves it back to ensure correct persistence behavior. |
| `testOngoingAndFinishedAndMarkAndAllDone()`      | Simulates real worker assignment progression: marking done, checking states, and verifying final status. |
| `testAllDoneUnknownAssignment()`                 | Ensures that querying a nonexistent assignment ID returns false for `allDone()`. |
| `testValues()`                                   | Validates enum constants returned by `AssignmentStatus.values()` method. |
| `testValueOf()`                                  | Confirms enum name strings correctly resolve to `AssignmentStatus` instances. |
| `testConstructorAndGetters()`                    | Validates that `Assignment` constructor sets all properties correctly and fields are retrievable. |
| `testUpdateStatusAndAddStatus()`                 | Checks `updateStatus()` and `addStatus()` operations for correctness and order. |
| `testSetAssignmentStatusByWorkerId()`            | Ensures `setAssignmentStatus()` sets correct value based on worker ID. |
| `testSetAssignmentStatusInvalidWorker()`         | Confirms that setting status for a non-existent worker ID throws `IllegalArgumentException`. |
| `testIsDone()`                                   | Verifies `isDone()` returns `true` only when all worker statuses are `DONE`. |
| `testGetAssignmentStatusByWorkerIdInvalid()`     | Ensures accessing a status for an unknown worker ID throws `IllegalArgumentException`. |

---
7. Tests for Chat History Storage (ChatHistoryDAO and ChatResponse)
  - Code: [ChatHistoryDAOTest.java](), [ChatResponseTest.java]() for the [ChatHistoryDAO.java]() and [ChatResponse.java]()
  - *Number of test cases: 6*
  - *Code coverage: 100% for ChatHistoryDAO and ChatResponse*
  - *Types of tests created and descriptions:*

| Test Method                                             | Description                                                                 |
|----------------------------------------------------------|-----------------------------------------------------------------------------|
| `testSaveAndLoadSession()`                               | Verifies that saving a prompt/answer pair under a session ID can be successfully retrieved. |
| `testGetAllSessionId()`                                  | Ensures that all session IDs are tracked and returned correctly after saves. |
| `testGetChatHistoryBySessionIdReturnsModifiableList()`   | Confirms the returned list is a **copy** and not tied to internal DAO state. |
| `testSaveWithoutIdGeneratesSequentialIds()`              | Tests `saveWithoutId()` functionality, ensuring unique session IDs are generated sequentially. |
| `testLoadUnknownSessionReturnsEmptyList()`               | Asserts that requesting a non-existent session returns a non-null, empty list. |
| `testConstructorAndGetters()`                            | Verifies the `ChatResponse` object returns correct values via its getters.  |

---
8. Tests for Maintenance Report DAO and Model
  - Code: [MaintenanceReportDAOTest.java](), [MaintenanceReportTest.java](), [IssueTypeTest.java](), [ReportStatusTest.java]()  
  - *Number of test cases: 16*
  - *Code coverage: ~100% for enums and model classes, ~95% for DAO logic*
  - *Types of tests created and descriptions:*

| Test Method                                      | Description                                                                 |
|--------------------------------------------------|-----------------------------------------------------------------------------|
| `testCreateAReport()`                            | Verifies that a report is correctly created with expected default fields like `SUBMITTED` status. |
| `testSubmitAndStateTransitionsAndQueries()`      | End-to-end test: submit a report, transition its state through all valid paths, and validate associated queries. |
| `testInvalidStateTransitions()`                  | Ensures invalid transitions (e.g., SUBMITTED → DONE) are correctly blocked. |
| `testGetReportUnknown()`                         | Confirms that requesting a non-existent report returns `null`. |
| `testConstructorAndGetters()`                    | Validates all field accessors of `MaintenanceReport` using full constructor. |
| `testSetters()`                                  | Tests the behavior of all setter methods on a `MaintenanceReport`. |
| `testValues()` (in `IssueTypeTest`)              | Confirms `IssueType` enum includes all expected constants in correct order. |
| `testValueOf()` (in `IssueTypeTest`)             | Ensures string-based enum lookup returns correct values for all `IssueType` values. |
| `testToString()`                                 | Tests human-readable string rendering for each `IssueType` enum constant. |
| `testValues()` (in `ReportStatusTest`)           | Confirms `ReportStatus` enum includes all workflow-related states. |
| `testValueOf()` (in `ReportStatusTest`)          | Ensures `ReportStatus.valueOf()` correctly resolves string constants. |


---
9. Tests for UserDAO, User Model, and UserRole Enum
  - Code: [UserDAOTest.java](), [UserTest.java](), [UserRoleTest.java]() for the [User.java]() and [UserDAO.java]()
  - *Number of test cases: 14*
  - *Code coverage: 100% for model, enum, and DAO methods*
  - *Types of tests created and descriptions:*

| Test Method                                | Description                                                                 |
|--------------------------------------------|-----------------------------------------------------------------------------|
| `testLoadUsersFromJSONWithNullContext()`   | Verifies that loading with null context initializes an empty user map.     |
| `testAddGetDeleteUser()`                   | Tests the full lifecycle: adding, retrieving, and deleting a user.          |
| `testGetAllUsersAndUpdateUser()`           | Confirms user list retrieval and field update logic works as expected.     |
| `testGetUserByEmail()`                     | Asserts that `getUserByEmail()` works for existing and unknown emails.     |
| `testGetAllByRole()`                       | Verifies that `getAllCitizen`, `getAllWorker`, and `getAllCoordinator` return filtered roles correctly. |
| `testGerUserByIdAlias()`                   | Tests `gerUserById()` alias method for ID-based lookup.                    |
| `testValues()` (in `UserRoleTest`)         | Checks that `UserRole` enum includes all defined roles in correct order.   |
| `testValueOf()` (in `UserRoleTest`)        | Ensures all `UserRole` values resolve correctly via `valueOf`.             |
| `testConstructorAndGetters()` (UserTest)   | Verifies `User` field values after using full constructor, and label rendering. |
| `testSetters()` (UserTest)                 | Checks all setter methods for `User` and confirms `toString()` omits password. |

---

10. Tests for ChatService
  - Code: [ChatServiceTests.java]() for the [ChatService.java]()
  - *Number of test cases: 8*
  - *Code coverage: 90%
  - *Types of tests created and descriptions:*

| Test Method                                 | Description                                                                                                                                      |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `testNewAskCreatesSessionAndPersists()`     | Ensures a fresh session ID is generated, the prompt/response pair is stored in the DAO, and the global session list size increments accordingly. |
| `testAskAppendsMessageToExistingSession()`  | Calls `ask()` on an existing ID and verifies the new prompt + answer are appended (order‑sensitive) without duplicating the session.             |
| `testGetChatHistoryReturnsSafeCopy()`       | Confirms that the list returned by `getChatHistoryBySessionId()` is a defensive copy—mutating it does **not** affect DAO storage.                |
| `testGetAllSessionIdReturnsImmutableView()` | Attempts to modify the collection from `getAllSessionId()` and expects `UnsupportedOperationException`, proving immutability.                    |
| `testResumeSessionRestoresConversation()`   | After a multi‑turn chat, calls `resumeSession()` and checks that the last assistant reply is echoed back and history length remains unchanged.   |
| `testConstructorWithNullDaoThrows()`        | Verifies that passing `null` for the DAO in the constructor triggers a `NullPointerException`, guarding against invalid wiring.                  |
| `testNewAskTrimsWhitespace()`               | Sends a prompt containing leading/trailing spaces and asserts that only the trimmed text is stored and echoed back.                              |
| `testAskWithEmptyMessageReturnsError()`     | Supplies an empty string to `ask()` and expects a predefined “empty prompt” error reply (or exception), validating input sanitation.             |

11. Tests for CitizenService
  - Code: [CitizenServiceTests.java]() for the [CitizenService.java]() implementation
  - Number of test cases: 3*
  - Code coverage: 100%
  - Types of tests created and descriptions:*

| Test Method                                   | Description                                                                                                                     |   |
| --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- | - |
| `submitReport_delegatesToDAO()`               | Passes a dummy `MaintenanceReport` and asserts that `submitReport()` returns `true`, flags DAO invocation, and forwards object. |   |
| `getAllSubmittedReports_returnsListFromDAO()` | Stubs DAO with one report for a citizen ID, calls `getAllSubmittedReports()`, and checks the returned list content & DAO args.  |   |
| `createAReport_passesThroughToDAO()`          | Verifies that `createAReport()` simply relays its arguments to DAO and returns the DAO’s exact `MaintenanceReport` instance.    |   |

12.Tests for CitizenService
  - Code: [CoordinatorServiceTests.java]() for the [CoordinatorService.java]() implementation
  - Number of test cases: 5*
  - Code coverage: 85%
  - Types of tests created and descriptions:*

| Test Method                                   | Description                                                                                                                                                              |
| --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `assignWork_updatesReportAndAddsAssignment()` | Checks that calling `assignWorkToWorkers()` marks the report as **WORKING**, persists the assignment via DAO, and returns `true`.                                        |
| `approveReport_delegatesToDAO()`              | Verifies that `approveReport()` forwards the report‑ID to the DAO and changes its state to **APPROVED**.                                                                 |
| `rejectReport_updatesTree_thenDAO()`          | Ensures `rejectReport()` first updates the search tree, then sets report status to **REJECTED** in the DAO.                                                              |
| `getAllLists_delegateCorrectly()`             | Confirms each getter (`getAllSubmittedReports`, `getAllApprovedReports`, `getAllWorkingReports`, `GetAllFinishedReports`, `getAllWorker`) relays to the proper DAO list. |
| `createAssignment_buildsFromDAOs()`           | Asserts that `createAssignment()` constructs an assignment with the provided worker IDs & instructions, wires report/coord IDs correctly, and returns the DAO product.   |


13. Tests for SearchService
   - Code: [SearchServiceTests.java]() for the [SearchService.java]() implementation
   - Number of test cases: 6*
   - Code coverage: 80%
   - Types of tests created and descriptions:*

| Test Method                              | Description                                                                                                           |
| ---------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `updateTree_delegatesToEngine()`         | Verifies that `updateTree()` forwards the report argument to the underlying `SearchEngine.updateSearchTree()` method. |
| `searchByDate_buildsCorrectQuery()`      | Ensures `searchByDate()` constructs `"date=<yyyy‑MM‑dd>"`, passes it to the engine, and returns the engine’s result.  |
| `searchByIssueType_buildsCorrectQuery()` | Checks that `searchByIssueType()` formats the query as `"issuetype=<TYPE>"` and relays it to the engine.              |
| `searchByLatitude_buildsCorrectQuery()`  | Confirms latitude helper builds `"latitude=<value>"` and triggers a search call.                                      |
| `searchByLongitude_buildsCorrectQuery()` | Confirms longitude helper builds `"longitude=<value>"` and triggers a search call.                                    |
| `searchReports_passesThroughVerbatim()`  | Asserts `searchReports()` sends the raw user query string to `SearchEngine.search()` unchanged.                       |

14.  Tests for SearchService
  - Code: [WorkerServiceTests.java]() for the [ WorkerService.java]() implementation
  - Number of test cases: 4*
  - Code coverage: 80%
  - Types of tests created and descriptions:*

| Test Method                                      | Description                                                                                                                                              |
| ------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `markAssignment_updatesReport_whenAllDone()`     | Marks an assignment as done when **all workers** finished: asserts DAO flagging, report status change to **DONE**, search‑tree update, and `true` return |
| `markAssignment_noReportUpdate_whenNotAllDone()` | Ensures that if `allDone()` is **false** the service skips report state/search updates while still recording `markAssignmentAsDone()` in the DAO         |
| `getOngoingAssignments_delegatesToDAO()`         | Stubs one ongoing assignment and confirms the service fetches exactly the DAO‑supplied list (reference equality check)                                   |
| `getFinishedAssignments_delegatesToDAO()`        | Mirrors the previous test for finished assignments, verifying direct delegation and unaltered list propagation                                           |

15. Tests for AppFacade
  - Code: [AppFacadeTest.java]() for the [ AppFacade.java]() implementation
  - Number of test cases: 5*
  - Code coverage: 70%
  - Types of tests created and descriptions:*

| Test Method                                    | Description                                                                                                                                                                                                  |
| ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `coordinatorAssignWork_flow()`                 | Simulates a coordinator assigning a report to a worker, then asserts: method returns `true`, stub `CoordinatorService` received the correct report ID & assignment, and report’s `assignmentId` set to `88`. |
| `citizenSubmitReport_generatesIdAndPersists()` | Calls `citizenSubmitReport()` and verifies the generated report ID (`55`) is returned *and* the same report instance is passed to `submitReport()` in the stub `CitizenService`.                             |
| `workerMarkAssignment_delegates()`             | Ensures `workerMarkAssignmentAsDone()` forwards assignment/report/worker IDs unchanged to the stub `WorkerService`.                                                                                          |
| `chatApis_proxyCorrectly()`                    | Checks chat façade helpers: `askFromNewChat()` and `askFromExistChat()` return the stubbed answers (“ans” / “ans2”) and correct session IDs (1 / 2).                                                         |
| `general_gettersAndSetters()`                  | Verifies façade passthroughs to `GeneralService`: `setCurrentLoginUser()`, `getCurrentLoginUser()`, `getAllUsers()`, and `gerUserById()` all return the exact stub instances.                                |





<br> <hr>



## Summary of Known Errors and Bugs

*[Where are the known errors and bugs? What consequences might they lead to?]*
*List all the known errors and bugs here. If we find bugs/errors that your team does not know of, it shows that your testing is not thorough.*

*Here is an example:*

1. *Bug 1:*
    - *A space bar (' ') in the sign in email will crash the application.*
    - ...

2. *Bug 2:*
3. ...

<br> <hr>


## Team Management

### Meeting Minutes
* Link to the minutes of your meetings like above. There must be at least 4 team meetings.
  (each committed within 2 days after the meeting)
* Your meetings should also have a reasonable date spanning across Week 6 to 11.*


- *[Team Meeting 1](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/items/meeting-record-2025-04-10.md?ref_type=heads)*
- *[Team Meeting 2](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/items/meeting-record-2025-04-17.md?ref_type=heads)*
- *[Team Meeting 3](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/items/meeting-record-2025-04-29.md?ref_type=heads)*
- *[Team Meeting 4](https://gitlab.cecs.anu.edu.au/u7804863/gp-25s1/-/blob/main/items/meeting-record-2025-05-08.md?ref_type=heads)*

<hr>

### Conflict Resolution Protocol

To ensure our team works smoothly and solves problems quickly, we have created this simple protocol. This plan follows Australian workplace practices, focusing on clear communication, responsibility, and teamwork. We will handle all issues **without external help or deadline extensions**.

---

#### How We Handle Conflicts

- **Step 1: Talk About It**  
  If anyone notices a problem, they must tell the team in our **daily stand-up meeting** or via **Slack** within **24 hours**. We want to fix issues early.

- **Step 2: Team Lead Steps In**  
  If the problem isn’t solved by talking, the team lead will talk privately with the people involved. The team lead will share what was discussed with everyone.

- **Step 3: Vote If Needed**  
  If we still can’t agree, we’ll have a team meeting. Everyone can share their ideas, and we’ll vote if needed.

- **Step 4: Write It Down**  
  Once we agree on a solution, we’ll write it in our **meeting notes** and share it with the team.

---

#### Specific Situations and Solutions

##### A Member is Sick in the Final Week

- **What to Do**:  
  - The sick member must tell the team within **24 hours**.  
  - Other team members will take over their tasks based on skills and current workload.  
  - We’ll focus on the most important tasks first.  

- **How to Prevent**:  
  - Assign backup people for critical tasks.  
  - Check in daily to spot health issues early.

##### A Member Didn’t Finish Their Task Before a Checkpoint

- **What to Do**:  
  - The team lead will talk to the member to understand why the task isn’t done.  
  - If it’s due to personal issues, others will help finish the task.  
  - If it’s due to lack of effort, the member has **24 hours** to complete it. If not, tasks will be given to others.  

- **How to Prevent**:  
  - Break tasks into smaller parts with clear deadlines.  
  - Review progress daily to catch delays early.

##### A Member Doesn’t Respond for Two Days

- **What to Do**:  
  - After **48 hours** without a response, the team lead will try to contact them by **phone or SMS**.  
  - If they still don’t respond, their tasks will be given to others.  
  - We’ll note this in our meeting notes and move forward.  

- **How to Prevent**:  
  - Share emergency contact details (e.g., phone numbers).  
  - Assign secondary owners for critical tasks.

##### Different Understandings of Requirements

- **What to Do**:  
  - Hold an urgent team meeting to clarify requirements.  
  - Review the project brief together.  
  - Vote if we can’t agree.  

- **How to Prevent**:  
  - Keep all requirements in a shared document.  
  - Review requirements regularly to stay aligned.

---

#### Team Responsibilities

- **Be Honest**: Tell the team about issues quickly.  
- **Be Responsible**: Own your tasks and let the team know if you’re struggling.  
- **Help Each Other**: Support teammates during busy times or unexpected problems.  

This plan helps us solve problems quickly and stay on track. By following these steps, we can finish the project on time without outside help.


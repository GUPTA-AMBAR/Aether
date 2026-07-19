import manager.JobManager;import manager.JobManager;
import retry.RetryManager;
import scheduler.Scheduler;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("      AETHER JOB PROCESSING ENGINE");
        System.out.println("========================================");

        RetryManager retryManager = new RetryManager(3, 1000, 2.0);

        JobManager jobManager = new JobManager(3, retryManager);

        Scheduler scheduler = new Scheduler(jobManager);

        scheduler.start();

        try {

            Thread.sleep(30000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

        System.out.println();
        System.out.println("Stopping Scheduler...");

        scheduler.stop();

        System.out.println();
        System.out.println("Waiting for workers to finish...");

        try {

            Thread.sleep(5000);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

        System.out.println();

        jobManager.printAllJobs();

        System.out.println();

        jobManager.printMetrics();

        jobManager.shutdown();

        System.out.println();
        System.out.println("========================================");
        System.out.println("Aether Shut Down Successfully.");
        System.out.println("========================================");

    }

}




//                                OR

//Scanner sc = new Scanner(System.in);
//
//while (true) {
//
//        System.out.println("\n===== AETHER MENU =====");
//    System.out.println("1. Email Job");
//    System.out.println("2. PDF Job");
//    System.out.println("3. Image Job");
//    System.out.println("4. Notification Job");
//    System.out.println("5. Exit");
//
//    System.out.print("Enter Choice : ");
//int choice = sc.nextInt();
//    sc.nextLine();
//
//    if (choice == 5) {
//        break;
//        }
//
//        System.out.print("Enter Job ID : ");
//String jobId = sc.nextLine();
//
//    System.out.print("Enter Job Name : ");
//String jobName = sc.nextLine();
//
//Job job = null;
//
//    switch (choice) {
//
//        case 1:
//job = new EmailJob(jobId, jobName, JobPriority.HIGH);
//            break;
//
//                    case 2:
//job = new PdfJob(jobId, jobName, JobPriority.MEDIUM);
//            break;
//
//                    case 3:
//job = new ImageJob(jobId, jobName, JobPriority.LOW);
//            break;
//
//                    case 4:
//job = new NotificationJob(jobId, jobName, JobPriority.HIGH);
//            break;
//
//default:
//        System.out.println("Invalid Choice");
//            continue;
//                    }
//
//                    jobManager.submitJob(job);
//}
//
//        jobManager.shutdown();
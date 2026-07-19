package job;

import enums.JobPriority;
import exception.JobExecutionException;

public class EmailJob extends AbstractJob {

    public EmailJob(String jobId, String jobName, JobPriority priority) {
        super(jobId, jobName, priority);
    }

    @Override
    public void execute() throws JobExecutionException {

        System.out.println("Sending Email : " + getJobName());

    }

//    @Override
//    public void execute() throws JobExecutionException {
//
//        if (Math.random() < 0.7) {
//            throw new JobExecutionException("Email Server Down");
//        }
//
//        System.out.println("Email Sent Successfully.");
//
//    }
}
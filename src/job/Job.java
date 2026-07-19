package job;

import enums.JobPriority;
import enums.JobStatus;
import exception.JobExecutionException;

public interface Job extends Comparable<Job> {
    void execute() throws JobExecutionException;
    String getJobId();
    String getJobName();
    JobPriority getPriority();
    JobStatus getStatus();
    void setStatus(JobStatus status);
}
package job;

import enums.JobPriority;
import enums.JobStatus;

public abstract class AbstractJob implements Job {

    private final String jobId;
    private final String jobName;
    private final JobPriority priority;
    private JobStatus status;

    public AbstractJob(String jobId, String jobName, JobPriority priority) {

        this.jobId = jobId;
        this.jobName = jobName;
        this.priority = priority;
        this.status = JobStatus.QUEUED;

    }

    @Override
    public String getJobId() {
        return jobId;
    }

    @Override
    public String getJobName() {
        return jobName;
    }

    @Override
    public JobPriority getPriority() {
        return priority;
    }

    @Override
    public JobStatus getStatus() {
        return status;
    }

    @Override
    public void setStatus(JobStatus status) {
        this.status = status;
    }

    @Override
    public int compareTo(Job that) {

        return Integer.compare(
                that.getPriority().getPriority(),
                this.priority.getPriority()
        );
    }

}
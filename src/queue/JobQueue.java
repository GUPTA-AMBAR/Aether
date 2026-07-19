package queue;
import job.Job;

import java.util.concurrent.*;

public class JobQueue {

    private final BlockingQueue<Job> queue;

    public JobQueue() {
        this.queue = new PriorityBlockingQueue<>();
    }

    public void submitJob(Job job) throws InterruptedException {
        queue.put(job);
    }

    public Job takeJob() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

}
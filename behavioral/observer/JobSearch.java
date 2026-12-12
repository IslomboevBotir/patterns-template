package behavioral.observer;

public class JobSearch {
    public static void main(String[] args) {
        PythonDeveloperJobSite jobSite = new PythonDeveloperJobSite();

        jobSite.addVacancy("First Python Position");
        jobSite.addVacancy("Second Python Position");

        Observer firstSubscriber = new Subscriber("Ivan Pupkin");
        Observer secondSubscriber = new Subscriber("Roma Jolud");

        jobSite.addObserver(firstSubscriber);
        jobSite.addObserver(secondSubscriber);

        jobSite.addVacancy("Third Python Position");
        jobSite.removeVacancy("First Python Position");
    }
}

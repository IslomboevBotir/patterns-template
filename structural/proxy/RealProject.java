package structural.proxy;

public class RealProject implements Project {
    private String path;

    public RealProject(String path) {
        this.path = path;
        load();
    }

    public void load() {
        System.out.println("Loading project..." + path + "...");
    }

    @Override
    public void run() {
        System.out.println("Running project..." + path + "...");
    }
}

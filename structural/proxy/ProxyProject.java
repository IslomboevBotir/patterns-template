package structural.proxy;

public class ProxyProject implements Project {
    private String path;
    private RealProject realProject;


    public ProxyProject(String path) {
        this.path = path;
    }


    @Override
    public void run() {
        if (realProject == null) {
            realProject = new RealProject(path);
        }
        realProject.run();
    }
}

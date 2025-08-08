package com.example.students;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class TomcatLauncher {
    private static final int PORT = 5002;
    private static final String CONTEXT_PATH = "";

    public static void main(String[] args) {
        try {
            new TomcatLauncher().start();
        } catch (Exception e) {
            System.err.println("Failed to start Tomcat server: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    public void start() throws LifecycleException {
        System.out.println("Starting embedded Tomcat server...");

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(PORT);
        tomcat.getConnector(); // Trigger the creation of the default connector

        // Get the webapp directory
        String webappDirLocation = getWebappDirLocation();
        Context context = tomcat.addWebapp(CONTEXT_PATH, webappDirLocation);

        // IMPORTANT: Enable JSP support
        context.addServletContainerInitializer(new org.apache.jasper.servlet.JasperInitializer(), null);

        // Set up resources for classes
        File additionWebInfClasses = new File("target/classes");
        if (additionWebInfClasses.exists()) {
            StandardRoot resources = new StandardRoot(context);
            resources.addPreResources(
                    new DirResourceSet(resources, "/WEB-INF/classes", additionWebInfClasses.getAbsolutePath(), "/")
            );
            context.setResources(resources);
        }

        System.out.println("Webapp directory: " + webappDirLocation);
        System.out.println("Server starting on port: " + PORT);

        tomcat.start();

        System.out.println("Tomcat server started successfully!");
        System.out.println("Application URL: http://localhost:" + PORT + "/students");
        System.out.println("Press Ctrl+C to stop the server...");

        tomcat.getServer().await();
    }

    private String getWebappDirLocation() {
        // For development, use src/main/webapp directly
        File devWebapp = new File("src/main/webapp");
        if (devWebapp.exists()) {
            return devWebapp.getAbsolutePath();
        }

        // Fallback for other scenarios
        return new File("webapp").getAbsolutePath();
    }
}
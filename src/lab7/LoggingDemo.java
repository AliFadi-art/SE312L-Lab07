package lab7;

import java.util.logging.*;
import java.io.File;

public class LoggingDemo {

    public static void main(String[] args) throws Exception {

        Logger logger = Logger.getLogger("Lab7Logger");

        File file = new File("thread-log.txt");

        FileHandler handler =
                new FileHandler(file.getAbsolutePath(), true);

        handler.setFormatter(new SimpleFormatter());

        logger.addHandler(handler);
        logger.setUseParentHandlers(false);

        logger.info("Producer started");
        logger.info("Producer created item: 1");
        logger.info("Producer created item: 2");
        logger.info("Consumer started");
        logger.info("Consumer processed item: 1");
        logger.info("All threads completed");

        handler.close();

        System.out.println("Log file created at:");
        System.out.println(file.getAbsolutePath());
    }
}
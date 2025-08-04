package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;
import java.util.concurrent.ForkJoinPool;



@SpringBootApplication
public class App implements CommandLineRunner
{
    private double minSizeFile = 0;

    @Override
    public void run(String... args) throws Exception
    {
        if (args.length > 0) {

            if (args.length == 1) {
                System.out.println("Поиск в директории: '" + args[0] + "' всех вложенных файлов");
            }
            if (args.length == 2) {
                System.out.println("Поиск в директории: " + args[0] + " вложенных файлов размером более " + args[1] + " Mb");
            }

             System.out.println("--------------------------------------------------------------------");


            if (args.length == 2 && args[1].matches("-?\\d+(\\.\\d+)?")) {
                minSizeFile = Double.valueOf(args[1])*1024;
            }
            FileSearchTask fileSearchTask = new FileSearchTask(new File(args[0]), minSizeFile);
            ForkJoinPool.commonPool().invoke(fileSearchTask);
            FileSearchTask.sortMap();

        } else System.out.println("Укажите путь к директории");
    }

    public static void main( String[] args )
    {
        SpringApplication.run(App.class, args);
    }
}

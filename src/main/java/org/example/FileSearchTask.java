package org.example;

import java.io.File;
import java.util.*;
import java.util.concurrent.RecursiveAction;

public class FileSearchTask extends RecursiveAction {
    private static double minSizeFile;

    private final File file;

    private static volatile Map<String,Long> map = new HashMap<String,Long>();

    public FileSearchTask (File file) {
        this.file = file;
    }

    public FileSearchTask (File file,double minSizeFile) {
        this.file = file;
        this.minSizeFile = minSizeFile;
    }

    @Override
    protected void compute() {
        List<FileSearchTask> tasks = new ArrayList<>();
        File[] files = file.listFiles();
        Object syncObject = new Object();
        if (files != null)
            for (File f : files) {
                if (f.isDirectory()) {
                    FileSearchTask newTask = new FileSearchTask(f);
                    tasks.add(newTask);
                    newTask.fork();
                } else  if (f.length()/1024 > minSizeFile){
                    synchronized (syncObject) {
                         map.put(f.getAbsolutePath(), f.length() / 1024);
                    }

                }
            }
        if (tasks.size() > 0) {
            for (FileSearchTask task : tasks) {
                task.join();
            }
        }
    }

    public static void sortMap (){
        List<String> list = new ArrayList<>();
        map = sortByValues(map);

        for (String name: map.keySet()) {
            String key = name;
            double value  = map.get(name);
            list.add(viewFileSize(value) + key);
        }

        for (int i= list.size()-1;i>=0;i--){
            System.out.println(list.get(i));
        }
        System.out.println("--------------------------------------------------------------------");
    }

    private static String viewFileSize(double fileSizeInKb){
        String str = "";
        if (fileSizeInKb/1048576 > 1){
            str+=getRoundingDouble(fileSizeInKb/1048576,2) +"Gb  ";
        } else if (fileSizeInKb/1024 > 1 ) {
            str+=getRoundingDouble(fileSizeInKb/1024,1) +"Mb  ";
        } else {
            str+=(long) fileSizeInKb +"Kb  ";
        }
        return str;
    }

    public static double getRoundingDouble(double meaning, int n) {
        int b = 10;
        int a = 10;
        for (int i = 1; i < n; i++) {
            b *= a;
        }
        meaning = (double) Math.round(meaning * b) / b;
        return meaning;
    }

   public static <K,V extends Comparable> Map<K, V> sortByValues(Map<K, V> map)
   {
       List<Map.Entry<K, V>> mappings = new ArrayList<>(map.entrySet());
       Collections.sort(mappings, Comparator.comparing(Map.Entry::getValue));

       Map<K, V> linkedHashMap = new LinkedHashMap<>();

       for (Map.Entry<K, V> entry: mappings) {
           linkedHashMap.put(entry.getKey(), entry.getValue());
       }

       return linkedHashMap;
   }

}

package LogsHandler;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.*;

public class LogProcessor {
    private List<String> ReadLogs;

    public LogProcessor(List<String> log) {
        this.ReadLogs = log;
    }

    public List<Map<String, Object>> ProcessLogs() {
        List<Map<String, Object>> logList = new ArrayList<>();
         for(String line : ReadLogs) {
             Map<String, Object> Log = new HashMap<>();
             String normalizedLine = line.replaceAll("\\s+", " ");
             int DateIndex = normalizedLine.indexOf(" ");
             int timeIndex = normalizedLine.indexOf(" ", DateIndex+1);
             int logTypeIndex = normalizedLine.indexOf(" ", timeIndex+1);
             int threadIndex = normalizedLine.indexOf(" ", logTypeIndex+1);
             int fileNameIndex = normalizedLine.indexOf(" ", threadIndex+1);
             int messageIndex = normalizedLine.indexOf(" ", fileNameIndex+1);
             String Message = normalizedLine.substring(messageIndex + 1);
             String timestamp = "";

             if(DateIndex != -1 &&  timeIndex != -1) {
                 timestamp = normalizedLine.substring(0, DateIndex) + "T" + normalizedLine.substring(DateIndex+1, timeIndex);
             }

             if(convertStringToTimestamp(timestamp) == null) {
                 // This is going to concatenate to current element. I want to tag to previous one
                 if(logList.size() > 0) {
                     Map<String, Object> lastLog = logList.get(logList.size() -1);
                     String oldMessage = String.valueOf(lastLog.get("message"));
                     lastLog.put("message", oldMessage.concat(line));
                 }
             } else {
                 Log.put("timestamp", convertStringToTimestamp(timestamp));
                 Log.put("logType", normalizedLine.substring(timeIndex+1, logTypeIndex));
                 Log.put("thread", normalizedLine.substring(logTypeIndex+1, threadIndex));
                 Log.put("fileName", normalizedLine.substring(threadIndex+1, messageIndex-2));
                 Log.put("message", Message);
             }

             if(!Log.isEmpty()) {
                 logList.add(Log);
             }
         };

         return logList;
    }

    private LocalDateTime convertStringToTimestamp(String timestamp) {
        try {
            return LocalDateTime.parse(timestamp);
        } catch(DateTimeParseException err) {
            System.out.println("Couldn't parse timestamp");
//            err.printStackTrace();
        }
        return null;
    }
}

import LogsHandler.LogProcessor;
import LogsHandler.LogReader;

import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LogReader logReader = new LogReader("C:\\Users\\bharg\\LoggingOrchestrator\\MockData\\mock_application.log");
        List<String> logs = logReader.ReadFile();

        LogProcessor logProcessor = new LogProcessor(logs);
        List<Map<String, Object>> _logs = logProcessor.ProcessLogs();

        _logs.forEach(System.out::println);
    }
}
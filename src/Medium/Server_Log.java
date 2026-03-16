package Medium;

import java.util.HashMap;
import java.util.Map;

public class Server_Log {

  /**
   * Given a log file, return IP address(es) which accesses the site most often.
   */

	public static String findTopIpaddress(String[] lines) {
        Map<String, Integer> ipCountMap = new HashMap<>();

        // Parse the log file and count occurrences of each IP address
        for (String line : lines) {
            String ip = extractIpAddress(line);
            ipCountMap.put(ip, ipCountMap.getOrDefault(ip, 0) + 1);
        }

        // Find the IP address with the maximum count
        int maxAccessCount = 0;
        String topIp = null;

        for (Map.Entry<String, Integer> entry : ipCountMap.entrySet()) {
            if (entry.getValue() > maxAccessCount) {
                maxAccessCount = entry.getValue();
                topIp = entry.getKey();
            }
        }

        return topIp;
    }

    private static String extractIpAddress(String line) {
        // Extract the IP address (assuming it's the first part of the line)
        return line.split(" ")[0];
    }
  
  public static void main(String[] args) {
    
  String lines[] = new String[] {
    "10.0.0.1 - log entry 1 11",
    "10.0.0.1 - log entry 2 213",
    "10.0.0.2 - log entry 133132" };
    String result = findTopIpaddress(lines);
    
    if (result.equals("10.0.0.1")) {
      System.out.println("Test passed");
      
    } else {
      System.out.println("Test failed");
      
    }  

  }
  
}
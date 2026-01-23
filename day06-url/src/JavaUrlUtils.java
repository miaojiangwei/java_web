import org.junit.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;

import java.net.URL;


public class JavaUrlUtils {

    public static void main(String[] args) throws Exception {

        //get请求
        //URL url = new URL("https://httpbin.org/get?name=John&age=20");
        URL url = new URL("https://www.baidu.com");

        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();

        httpURLConnection.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));

        String line = null;
        while ((line = in.readLine()) != null) {
            System.out.println(line);
        }
        System.out.println("打印完毕");
    }

    @Test
    public void postTest() throws Exception {
        // 2. POST 请求示例
        URL postUrl = new URL("https://httpbin.org/post");
        HttpURLConnection postConn = (HttpURLConnection) postUrl.openConnection();
        postConn.setRequestMethod("POST");
        postConn.setDoOutput(true); // 允许写入数据
        postConn.setRequestProperty("Content-Type", "application/json");

        String json = "{\"username\":\"john\",\"password\":\"123456\"}";
        try (OutputStream os = postConn.getOutputStream()) {
            os.write(json.getBytes());
            os.flush();
        }

        BufferedReader postIn = new BufferedReader(new InputStreamReader(postConn.getInputStream()));
        String line = null;
        System.out.println("POST 响应：");
        while ((line = postIn.readLine()) != null) {
            System.out.println(line);
        }
        postIn.close();

    }
}

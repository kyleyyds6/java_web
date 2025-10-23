package com.learning;

import java.io.*;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class Handler implements Runnable {

    private final Socket socket;

    public Handler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                Socket clientSocket = this.socket;
                InputStream inputStream = clientSocket.getInputStream();
                OutputStream outputStream = clientSocket.getOutputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8))
        ) {
            // 读取HTTP请求
            String firstLine = reader.readLine();
            if (firstLine == null || firstLine.isEmpty()) {
                return;
            }
            String[] parts = firstLine.split(" ");
            String method = parts[0];
            String url = parts[1];
            System.out.println("Request: " + method + " " + url);

            // 解析URL，获取请求的文件路径
            String path = URLDecoder.decode(url, "UTF-8");
            if ("/".equals(path)) {
                path = "/a.html"; // 默认文件
            }

            // 拼接资源路径
            String resourcePath = "html" + path;
            try (InputStream is = Server.class.getClassLoader().getResourceAsStream(resourcePath)) {
                if (is != null) {
                    // 发送成功响应
                    // 读取html文件，转换为字符串
                    String data = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))
                            .lines()
                            .collect(java.util.stream.Collectors.joining("\n"));

                    int length = data.getBytes(StandardCharsets.UTF_8).length;

                    writer.write("HTTP/1.1 200 OK\r\n");
                    writer.write("Connection: keep-alive\r\n");
                    writer.write("Content-Type: text/html\r\n");
                    writer.write("Content-Length: " + length + "\r\n");
                    writer.write("\r\n"); // 空行标识Header和Body的分隔
                    writer.write(data);
                } else {
                    // 文件不存在，返回404 Not Found
                    String body = "<html><body><h1>404 Not Found</h1></body></html>";
                    writer.write("HTTP/1.1 404 Not Found\r\n");
                    writer.write("Content-Type: text/html; charset=utf-8\r\n");
                    writer.write("Content-Length: " + body.getBytes(StandardCharsets.UTF_8).length + "\r\n");
                    writer.write("\r\n");
                    writer.write(body);
                }
            }
            writer.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
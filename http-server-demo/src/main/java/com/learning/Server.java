package com.learning;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    public static void main(String[] args) {
        // 1.创建一个线程池，用于处理客户端的并发请求
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        // 2.创建一个ServerSocket，并指定监听的端口号
        try (ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("服务器已启动，等待客户端连接...");
            while (true) {
                // 3.调用accept()方法，等待客户端的连接
                Socket socket = serverSocket.accept();
                System.out.println("接收到新的客户端连接：" + socket.getInetAddress().getHostAddress());

                // 4.每当有新的客户端连接时，就从线程池中取出一个线程来处理该请求
                executorService.submit(new Handler(socket));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
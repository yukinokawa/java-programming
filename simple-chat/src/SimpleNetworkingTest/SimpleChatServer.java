package SimpleNetworkingTest;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.Buffer;
import java.util.ArrayList;

public class SimpleChatServer {
    private ArrayList<PrintWriter> writers = new ArrayList<>();

    public void go() {
        try {
            ServerSocket server = new ServerSocket(5000);

            while(true){
                Socket s = server.accept();
                echoMessages(s);
            }
        } catch (Exception e) {

        }
	}

	private void echoMessages(Socket sock) {
        new Thread(() -> {
            PrintWriter writer = null;
            try {
                writer = new PrintWriter(sock.getOutputStream());
                BufferedReader reader = new BufferedReader(new InputStreamReader(sock.getInputStream()));

                synchronized (writers){
                    writers.add(writer);
                }

                String msg;
                while ((msg = reader.readLine()) != null) {
                    synchronized (writers) {
                        for (PrintWriter w : writers) {
                            w.println(msg);
                            w.flush();
                        }
                    }
                }
            } catch (Exception e) {
            } finally { // 수정: 연결이 강제로 끊겨도 목록에서 삭제
                synchronized (writers) {
                    writers.remove(writer);
                }
            }
        }).start();
	}
}

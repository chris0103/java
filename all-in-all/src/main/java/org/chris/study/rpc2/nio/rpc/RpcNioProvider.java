package org.chris.study.rpc2.nio.rpc;

import org.chris.study.rpc2.nio.common.BeanContainer;
import org.chris.study.rpc2.nio.service.HelloService;
import org.chris.study.rpc2.nio.service.HelloServiceImpl;
import org.chris.study.rpc2.nio.niomultipart.RpcNioMultServer;

import java.io.IOException;

public class RpcNioProvider {

    public static void main(String[] args) {
        HelloService helloService = new HelloServiceImpl();
        BeanContainer.addBean(HelloService.class, helloService);
        startMultRpcNioServer();
    }

    public static void startMultRpcNioServer() {
        Runnable r = () -> {
          try {
              RpcNioMultServer.start();
          } catch (IOException e) {
              e.printStackTrace();
          }
        };
        Thread t = new Thread(r);
        t.start();
    }
}

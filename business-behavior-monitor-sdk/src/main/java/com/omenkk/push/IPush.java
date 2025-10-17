package com.omenkk.push;


import com.omenkk.model.LogMessage;

/**
 * @author omenkk7
 * @description 日志推送
 * @create 2025/10/17
 */
public interface IPush {

    //开启客户端
    void open(String host, int port);

    //推送消息
    void send(LogMessage logMessage);


}

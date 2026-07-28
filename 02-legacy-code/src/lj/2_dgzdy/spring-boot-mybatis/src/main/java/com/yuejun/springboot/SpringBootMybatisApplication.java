package com.yuejun.springboot;



import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import java.net.InetAddress;
import java.net.UnknownHostException;

@MapperScan(value = "com.yuejun.springboot.mapper")
@SpringBootApplication
@Slf4j
public class SpringBootMybatisApplication {

	public static void main(String[] args) throws UnknownHostException {
		ConfigurableApplicationContext application =SpringApplication.run(SpringBootMybatisApplication.class, args);
		Environment env =  application.getEnvironment();
		String ip = InetAddress.getLocalHost().getHostAddress();
		String port = env.getProperty("server.port");
		log.info("\n----------------------------------------------------------\n\t" +
				"ServerApplication is running! Access URLs:\n\t" +
				"Local: \t\thttp://localhost:" + port + "/\n\t" +
				"Swagger文档: \thttp://" + ip + ":" + port + "/doc.html\n" +
				"----------------------------------------------------------");
	}
}

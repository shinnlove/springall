# springall
spring技术选型集成，不同分支代表不同技术选型，集成了常用技术的spring分支，不再零散。

## 按主题选分支

每个链接都直接打开对应分支的源码。查看依赖时，请打开所选分支根目录的 `pom.xml`。

| 主题 | 分支 |
|---|---|
| 基础工程与日志 | [master](https://github.com/shinnlove/springall/tree/master) · [spring-log4j2](https://github.com/shinnlove/springall/tree/spring-log4j2) · [spring-logback](https://github.com/shinnlove/springall/tree/spring-logback) |
| 算法与 Java 运行机制 | [algorithm](https://github.com/shinnlove/springall/tree/algorithm) · [jvm](https://github.com/shinnlove/springall/tree/jvm) · [jni](https://github.com/shinnlove/springall/tree/jni) |
| 缓存、分布式锁与限流 | [appcache](https://github.com/shinnlove/springall/tree/appcache) · [redis](https://github.com/shinnlove/springall/tree/redis) · [distributelock](https://github.com/shinnlove/springall/tree/distributelock) · [limitrate](https://github.com/shinnlove/springall/tree/limitrate) |
| 消息与数据变更 | [kafka](https://github.com/shinnlove/springall/tree/kafka) · [spring-kafka](https://github.com/shinnlove/springall/tree/spring-kafka) · [rocketmq](https://github.com/shinnlove/springall/tree/rocketmq) · [canal](https://github.com/shinnlove/springall/tree/canal) |
| 服务调用与网页抓取 | [dubbo](https://github.com/shinnlove/springall/tree/dubbo) · [rpcservice](https://github.com/shinnlove/springall/tree/rpcservice) · [http-restful](https://github.com/shinnlove/springall/tree/http-restful) · [crawler](https://github.com/shinnlove/springall/tree/crawler) |
| 数据访问与支付 | [springjpa](https://github.com/shinnlove/springall/tree/springjpa) · [wechatpay](https://github.com/shinnlove/springall/tree/wechatpay) |
| 任务调度与分布式计算 | [elasticjob](https://github.com/shinnlove/springall/tree/elasticjob) · [hadoop](https://github.com/shinnlove/springall/tree/hadoop) · [storm](https://github.com/shinnlove/springall/tree/storm) |

选 Kafka 示例时，`kafka` 分支直接声明了 `kafka-clients` 依赖，`spring-kafka` 分支还声明了 `spring-kafka`。对比日志配置可分别查看 `spring-log4j2` 和 `spring-logback`，查找 Jersey 客户端依赖可从 `http-restful` 的 `jersey-client` 入手。

## master

主版本就是apache log4j2的集成和spring标准全套（含日志、拦截器、过滤器、工具类）、空工程项目。
适合快速检出。

## algorithm
使用Java语言实现一些算法，如果要查看C语言实现相关算法，请参照[C算法](https://github.com/shinnlove/algorithm)。

## appcache

应用级缓存Guava、EhCache、MapDB使用示例。

## canal

基于阿里开源DB日志订阅`canal`组件消费DB变更消息的客户端使用示例。

## crawler

java爬虫和网页解析。

## distributelock

基于redis和zookeeper的分布式锁使用示例。

## dubbo
多模块的spring项目，提供dubbo服务发布引用的一些示例。

## elasticjob
分布式定时任务调度与分片演示。

## hadoop
基于原生Map-Reduce编写框架并行计算demo。

## jni
Java本地方法类库编写与调用(类库代码没有放在github上)。

## jvm
Java虚拟机相关原理探究。包含ClassLoader解读、使用、跨ClassLoader反射调用、SPI演示等。
其中最重要part是关于Class文件的解析，将根据JVM源代码实现原理，从文件0101数据中解析出一个类字段、方法和字节码等。

## kafka
spring集成kafka并且投递消息的demo。

## limitrate

应用级限流。

## redis
Java使用Jedis连接redis并进行一些集合运算。

## rocketmq

分布式消息中间件`RocketMQ`的解读和用法。

## rpcservice

spring集成各类rpc服务的方式

## springjpa

spring快速集成jpa、自动化接口实现的示例。

## storm
基于apache storm框架编写的流式处理demo。

## wechatpay
手写的完整的微信支付版本。代码非常精彩，值得一读！


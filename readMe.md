# Recap

IOC -> Inversion of control 
It is a principle in software engg which transfer the control of objects to a framework.

How to acheive IOC -> Dependency Injection, Stragerty design patter, factory pattern


Dependency Injection -> Design pattern that allows an object to supply its dependency instead of hard coding 
or created within the object itself.

2 ways to do DI
- Constructor -> create param const
- setter -> Autowired



500 classes -> beans/object, mark all these either with annotation or xml taggings

spring will look into the list classes and then create beans one by one and will place in the container.  

why IOC ? -> 

ApplicationContext -> aggressive loader , at the start of app it will create all the beans and
place in container.

BeanFactory  -> Lazy loader , when bean required then it will be created



## way to create beans
- XML based
- Annotation based (Configuration)
- Annotation based (Component) -> most widely used way

# Scope of a bean 
Singleton by default

Singleton -> Lets you ensure that a class has only one instance,
while providing a global access point to this instance.


Design patterns
- Creational → creation of objects
- Behavioral 
- Structural

important interview question ->
- singleton bean (one instance per container (ApplicationContext)) vs singleton class (one object per app)
- Controller vs RestController


# Annotations
- Configuration
- Bean
- Component
- SpringBootApplication -> Configuration -> it indicates that class contains spring beans definition
- EnableAutoConfiguration  -> automatically configure 
- ComponentScan -> enables component scanning for package of annotated class and its subpackages. spring will
discover and register spring component
- Autowired
- RestController -> Controller, ResponseBody
- GetMapping
- PathVariable - it is used to bind the URI template variable to method parameter.
- RequestParam - it is used to bind the web request param to method param.
- RequestBody

Component -> Service (Business logic), Repository (Database related interactions)

MVC -> Model View Controller


layers in an app
- Controller - api methods
- Service - contains business logic
- repository - DB interaction

Rest API ? 

http methods -> get post put del


tell me about different annotation you know in springboot
what different kind of exceptions you encountered while working with springboot
NoSuchBeanDefinition -> 
NoUniqueBeanDefinition -> Student class and I have 2 student objects - Ambuigity 












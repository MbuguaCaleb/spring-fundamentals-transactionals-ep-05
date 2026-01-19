**Transactional in Spring**

```
Transactional annotation in Spring is an Aspect.
Aspect is just a decorator that adds new functionality to your code

Transactions and transactionability is seen in the service classes.
For my own classes that i am writing, it is best to use the stereotype annotations

```

**Why do we need a platform Transaction Manager?**

```
Imagine you throw an exception after a database call that was not complete!!!
You will end up saving a lot of data to the DB yet you have not accomplished your earlier goal.
We would like our code operations to be as a group
either we execute all of them ( including DB calls and end of the process) or None at All
This is atomicity.

It is not good for the second operation to be done if the first has failed.
(Best use case for transactions)
(Atomicity of the Transaction)

Inside a Transaction we either execute all the Operations or None of them
Thus we avoid logic incosistencies of the data.


```

**Enabling Transactionability**

```
1.In the project config, i need to annotate with @Enable


@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = {"repositories","services"})
public class ProjectConfig {

//datasource

//JDBC Template

//Platform Transaction Manager

}

2.Above the methods that we want to be transactions we annotate with 
@Transactional

The platform Transaction Manager Bean, will be given the mandate to manage the execution
of this method.

If there is any exeception thrown during the execution of the method, the transaction will be
automatically rolled back.


N/B
Tranactionals use AOP in the background for rolling back.

wow, Transactions Help us avoid getting into logical inconsistencies with our data

```

**Rules for Transactional**

```
1.Roll Back for transacionals by default only happens for runtime exceptions.
 (Any other exception will not be caught by the transactional by default.
 
 (By default transactions are only rolled back for Runtime exceptions and not 
 checked exceptions)
 
 [There are a lot of rules about transactions and transactionability]
```

**Conclusion**

```
Including Transactions and Transactional adds atomicity to our use cases.
The ability to easily rollback when needed.

By default transactional rolls back runtime exceptions but does not roll back checked 
Exceptions

But remember Spring is a framework and is very configurable, we can always change the defaults
when need Be.

 @Transactional(noRollbackFor = RuntimeException.class)

For Transaction to Work when annotated inside a Method,the exception should be propagated outside
the method,

 @Transactional
    public void addOneProduct(){
        //throw new RuntimeException(":(");

        //when i throw and treat an exception
        // is a transactional going to be rolled when?
        try {
            productRepository.addProduct("Juice");

            throw new RuntimeException(":(");
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }
    
in the above example, @transaction will not work since the exception has not been propagated outside the method
(When you catch an exception inside a method, it actually means you have handled for it)

In a Transactional if one of the Operations inside a use case has failed, neither of the others should persist.
So Transactional will not rollback because it assumes you have handled for it.

wow, it is about therowing the exception and propagating it it to the aspect
The aspect is somewhore around the method..it the exception is not thrown the aspect will never see.

```
**Notes By**

```
Mbugua Caleb
```
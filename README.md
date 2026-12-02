# Virtual ER Simulation (CE303)

This project is a simulated hospital ER environment. It handles patients coming through from either an Ambulance or the Reception.
<br> It processes them and then send them to be triaged and will assign them a wing to go to for proper investigation to their problem.
<br> <br> The server runs on the port 8888
## 1. Compiling 

You must compile the program in the terminal before you run the program. 
<br> You will have to recompile if you make any changes to the source code.
``` bash
    javac *.java
```

## 2. Classes
| Classes       | Purpose                                                                                                                   |
|---------------|---------------------------------------------------------------------------------------------------------------------------|
| Patient       | Contains the Patient's information                                                                                        |
| Investigation | Checks injury and gives out treatment outcome                                                                             |
| Ambulance     | Client connection that allows Patient to skip Triage                                                                      |
| Reception     | Client connection that adds patients to the main server either from a file or from user input                             |
| Triage        | Processes incoming patients, gets the patient seen and assigns them to the right ward                                     |
| ER            | Main server that keeps track of the whole department, listens to Triage and Ambulance to know where to place the patients |
| LimboPatient  | A wrapper class that stores a Patient object along with the ward they are waiting to enter.                               |
    
    
## 3. Command Line Usage
### Starting the ER Server
First, you have to compile the source code then start the server.
``` bash
    javac *.java
```
```bash
    java ER
```

#### Server started
When the server starts successfully, it should display the message:
```bash
Waiting for Incoming connections on port 8888

```
Once the server has been started, it can be connected with two clients 
being:<br> Ambulance and Reception

### Ambulance Input
Ambulance allows incoming patients to bypass the Triage stage 
and be sent directly to the appropriate ward. <br>

<br> The input format is:

```bash
    "FirstName LastName" "YYYY-MM-DDTHH:MM" "Injury"
```
The letter T is required for separating the date from the time.<br>
<br> For Example:

```bash
    java Ambulance "Jason Duval" "1999-01-20T23:52" "Fever"
```


### Reception Input
Reception supports two modes of operation: using a file or entering patient records manually:

#### Using a file
Pass the filename as an argument:

```bash
    java Reception "filename.txt"
```
This reads the patient data off the file and adds to the patient queue.
#### Manual Input
Run Reception without any arguments
```bash
    java Reception
```
You are able to input patient records directly into the Terminal. <br>

<br> Example:

```bash
    "FirstName LastName", "YYYY-MM-DD HH:MM", "Injury"
```
Unlike Ambulance's input, date and time is separated by a space instead of T.

## 4. Notable Features
- **Multithreading** - It allows three triage nurses to work on patients concurrently.
- **Multiple Connections** - The server can handle multiple connections 
- **Wing Management** - Patients are assigned to Major and Minor wings depending on their injury.
- **Ambulance Admission** - Ambulance can admit Patients to wings by skipping the Triaging process.
- **Live Dashboard** - A live dashboard to show what is happening to each patient in real time.
- **Limbo Queue** - Patients are placed in Limbo to wait for a cubicle when the wards are full.
- **Final Statistics** - After the simulation ends, the server displays stats such as the patient numbers, Limbo information and average wing completion time.
## 5. Known Limitations
The Virtual ER Simulation can only process the Injuries listed in the ``` Triage.java ``` file which are:
- Chest Pain
- Head Injury
- Ankle Sprain
- Fever

The investigation times are simulated and shortened so that it can be tested instead of having to wait the real times a hospital would
## 6. Self Reflection
Working on this project has helped me improve my understanding of Java <br> 
especially with multithreading, the use of socket connections and simultaneous data handling <br>
<br>
One of the most challenging parts was the ER class and getting the sockets working properly <br>
as creating that whole file took way longer than I expected it would have since it has to pass a lot of stuff back and forth 
and also has many methods to keep track of. Thankfully, having it on a github repository allowed me to <br>
keep track of what parts I had already worked on and older versions to go back to when I broke a part of it. <br>
<br>
One part I am proud of is having the ```LimboPatient``` wrapper class because it allows for the Limbo queue to be in effect but mainly I am proud of it because
of having both it and ```Investigation``` allowed for easier access between the files as I wouldn't have to read long files to find the small issue
I would need to change <br>
<br>
I now have a better understanding of client-server communication and synchronisation between threads which will help me in the future with programming.
Overall, I have a good understanding of how multiple parts of a large system work in tandem.

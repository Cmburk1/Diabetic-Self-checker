# Diabetes Checker Application for Patient and Medical Professional Use

## Menu
- [Requirements](#requirements)
  - [Functional](#functional)
  - [Non-Functional](#non-functional)
- [Methodology](#methodology)
- [UML](#uml)
- [Modules](#modules)
- [Use](#use)
- [Next Steps](#next-steps)

## Requirements
### Functional
To build an application that can be used by both patients and medical professionals to evaluate a users diabetes:

The application should be able to evaluate and give some directions on the user's input and recommend the next steps.

It should also store the user's data and generate a report for medical professionals.

The application must integrate an AI model trained using documents from Diabetes UK[[1]](#1) to give some guide 
guides to the users based on their input.

- Doctors can use the AI model to evaluate metrics and assist in writing medical reports.

- Patients can use the application to track the progression of their medical history and receive recommendations for 
the next steps.

### Technical
The application will run on JAVA and must allow users to input data based upon a prompt, when the user has completed this, the application must be able to put some output
to the user regarding avdice base upon their answers.

---
#### References
<a id="1">[1]</a>
Diabetes UK - Know Diabetes. Fight Diabetes.
[https://www.diabetes.org.uk/](https://www.diabetes.org.uk/)

## Methodology
Due to size of project team and application we need to build as a team we decided that an Agile Scrum methodology would
be used.

We went with the agile approach so that we could be flexible to changing requirements and/or new features and so that we
could break development into iterative pieces of work that could be assigned to all team members.

To ensure we could track progress a Jira board was set up.
https://uucom809.atlassian.net/jira/core/projects/COM/board****

We have also created a project burndown chart to ensure progress does not stall and any blockers can be called out as 
and when they are encountered.

For specialist roles Ciaran & Mark are taking on role as Subject Matter Experts given their familiarity 
with Diabetes, use cases and given their respective backgrounds in that field. We feel they are best served to identify 
customer needs and feedback to the product owner throughout course of the project.

Eduardo is taking on role as Product Owner and is managing product backlog optimising value of the product. Eduardo 
is also taking lead developer role responsible for overall code design.

Paul is taking on role of Scrum Master overseeing the Jira board and the Github repository and remove any obstacles
trying to support Eduardo with code design.

Andrew is taking on role of tester and will compile the test plan and carry out unit testing at that stage.

Ronan will be responsible for communication with end users, will oversee the file management aspect of our solution
and is put together our PowerPoint presentation and content at our final Sprint Review when we present our application
to the University.

All team members will also act as the development team and will each be assigned their own development package to
complete.

## UML
- Flow:
  - [Diagram](./doc/FlowDiagram.mmd)
  ```mermaid
  flowchart TD
    subgraph "Patient Visiting Doctor"
      D[Doctor👤] --> RD[Registration]
      D --> RPV[Record Patient Visit]
      RPV --> NP{New Patient?}
      NP -->|Yes| RP[Register Patient]
      NP -->|No| RMHD[Review Medical History]
      RP --> RPM[Record Patient Metrics]
      RMHD --> RPM
      RPM --> |Communicate with AI|EM[Evaluate Metrics]
      EM --> UMH[Update Medical History]
    end
    subgraph "Self-Care by Patient"
      RP[Registration] --> P[Patient👤]
      P --> RMHP[Review Medical History]
      RMHP --> CS[Complete Survey]
      CS --> |Communicate with AI|RR[Receive Recommendations]
    end
  ```
- Use Cases:
  - [Text](./doc/UseCasesText.md)
  - [Diagram](./doc/UseCasesDiagram.mmd)
- Classes:
  - [Diagram](./doc/ClassDiagram.mmd)

## Modules
- [User](./src/user): Contains information and logic about users, whether they are a doctor or a patient.
- [Visit](./src/visit): Manages information and logic related to visits, including metrics, medical history, and 
  recommendations.
- [Bot (IA)](./src/bot): Handles the integration logic for the AI model. This version utilizes the [Gemini API](https://ai.google.dev/gemini-api/docs)
- [Data](./src/data): Manages the logic for storing and retrieving data from the database. This version utilizes [text 
  files](./data/data.txt).

## Use
...

## Next Steps
...

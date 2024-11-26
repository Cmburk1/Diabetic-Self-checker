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
To build an application that can be used by both patients and medical professionals to check for diabetes:

The application should be able to evaluate and give some directions on the user's input and recommend the next steps.

It should also store the user's data and generate a report for medical professionals.

The application must integrate an AI model trained using documents from Diabetes UK[[1]](#1) to give some guide 
guides to the users based on their input.

- Doctors can use the AI model to evaluate metrics and assist in writing medical reports.

- Patients can use the application to track the progression of their medical history and receive recommendations for 
the next steps.

### Technical
...

---
#### References
<a id="1">[1]</a>
Diabetes UK - Know Diabetes. Fight Diabetes.
[https://www.diabetes.org.uk/](https://www.diabetes.org.uk/)

## Methodology
...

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

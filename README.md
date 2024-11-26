# Diabetes Checker Application for Patient and Medical Professional Use

## Menu
- [Requirements](#requirements)
  - [Functional](#functional)
  - [Non-Functional](#non-functional)
- [Methodology](#methodology)
- [UML](#uml)
  - [Flow](#flow)
  - [Use Cases](#use-cases)
  - [Classes](#classes)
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
- 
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
    subgraph Patient visiting Doctor
        A[Doctor] -->B(Get Patient Visit)
        B --> C{First Time?}
        C -->|Yes| D[Register Patient]
        C -->|No| E[Check Medical History]
        D --> F[Take Metrics]
        E --> F
        F --> |Communication to IA|G[Evaluate]
        G --> I[Write Medical History]
    end
    subgraph Patient taking care by himself
        J[Patient] -->K[Check Medical History]
        K --> L[Take Survey]
        L --> |Communication to IA|M[Get recommendations]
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

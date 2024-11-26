# Diabetes Checker Application for Patient and Medical Professional Use

## Requirement
To build an application that can be used by both patients and medical professionals to check for diabetes:
The application should be able to provide a diagnosis based on the user's input and recommend the next steps. It should also store the user's data and generate a report for medical professionals.

The application integrates an AI model trained using documents from Diabetes UK[[1]](#1) to predict the user's diabetes risk based on their input.

Doctors can use the AI model to evaluate metrics and assist in writing medical reports.

Patients can use the application to track the progression of their medical history and receive recommendations for the next steps.

### References
<a id="1">[1]</a>
Diabetes UK - Know Diabetes. Fight Diabetes.
[https://www.diabetes.org.uk/](https://www.diabetes.org.uk/)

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

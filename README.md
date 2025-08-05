# Latent Semantic Indexing Web Application (JSF + PrimeFaces)

A web-based Java application that demonstrates **Latent Semantic Indexing (LSI)** for semantic document similarity analysis. This project uses **JavaServer Faces (JSF)** and **PrimeFaces** for the UI, allowing users to input or upload documents and calculate similarity based on TF-IDF and SVD.

## 🎓 Thesis Project Overview

This application was developed as part of a thesis to explore **document similarity** using latent semantic structures. Users can submit text content and view semantic similarity scores in real-time using a modern web interface.

---

## 🧰 Tech Stack

| Layer        | Technology             |
|--------------|------------------------|
| Language     | Java                   |
| Web Framework| JSF (JavaServer Faces) |
| UI Library   | PrimeFaces             |
| Build Tool   | Maven (recommended) or Manual Compilation |
| Server       | Apache Tomcat          |
| NLP Logic    | Custom TF-IDF + SVD Implementation |
| Deployment   | WAR archive (Web App)  |

---

## 🌐 Features

- 📤 Upload or input multiple documents via web UI
- 📊 Calculate TF-IDF values for each document
- 🔻 Perform **Singular Value Decomposition (SVD)** for dimensionality reduction
- 🧠 Use **Cosine Similarity** to compare document vectors
- 📈 Display results with styled PrimeFaces components (tables, panels, etc.)
- 💬 Multilingual support possible (UTF-8 input)

---

## 📁 Project Structure
LSI_thesis_prj/
├── src/
│   └── com/lsi/
│       ├── Document.java
│       ├── LsiCalculator.java
│       ├── TfIdfUtils.java
│       └── LsiBean.java         # Managed Bean for JSF
├── WebContent/
│   ├── index.xhtml
│   ├── results.xhtml
│   └── WEB-INF/
│       └── web.xml
└── README.md

Core Algorithms
	•	TF-IDF: Computes the importance of terms in a document relative to the corpus
	•	SVD: Reduces term-document matrix into latent semantic space
	•	Cosine Similarity: Measures angle between document vectors to evaluate similarity

 Future Enhancements
	•	File upload support for .txt documents
	•	Chart visualizations with PrimeFaces Charts
	•	Export similarity matrix as CSV or Excel
	•	Add user login and document history (with DB)
	•	REST API integration (Spring Boot microservice layer)

 👤 Author

Htet Aung Naing
📍 Toronto, Canada
📧 hanmaple92@gmail.com
https://github.com/htet-25

Acknowledgements
	•	This project was developed as part of an academic thesis on semantic similarity and document analysis.
	•	Concepts based on foundational NLP and Information Retrieval techniques.

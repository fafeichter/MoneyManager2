<div align="center">

[![CI/CD](https://img.shields.io/github/actions/workflow/status/fafeichter/MoneyManager2/ci-cd.yml?branch=main&style=flat&logo=githubactions&logoColor=white&label=CI%2FCD)](https://github.com/fafeichter/MoneyManager2/actions/workflows/ci-cd.yml)
[![Qodana](https://img.shields.io/github/actions/workflow/status/fafeichter/MoneyManager2/qodana_code_quality.yml?branch=main&style=flat&logo=jetbrains&logoColor=white&label=Qodana)](https://github.com/fafeichter/MoneyManager2/actions/workflows/qodana_code_quality.yml)
[![Deployment](https://img.shields.io/github/deployments/fafeichter/MoneyManager2/production?style=flat&label=deployment)](https://github.com/fafeichter/MoneyManager2/deployments)

[![Last Commit](https://img.shields.io/github/last-commit/fafeichter/MoneyManager2?style=flat)](https://github.com/fafeichter/MoneyManager2/commits)
[![Issues](https://img.shields.io/github/issues/fafeichter/MoneyManager2?style=flat)](https://github.com/fafeichter/MoneyManager2/issues)
[![PRs](https://img.shields.io/github/issues-pr/fafeichter/MoneyManager2?style=flat)](https://github.com/fafeichter/MoneyManager2/pulls)
![GitHub repo size](https://img.shields.io/github/repo-size/fafeichter/MoneyManager2)
[![License](https://img.shields.io/badge/license-MIT-blue?style=flat)](LICENSE)

![Java](https://img.shields.io/badge/dynamic/toml?url=https%3A%2F%2Fraw.githubusercontent.com%2Ffafeichter%2FMoneyManager2%2Fmain%2Fgradle%2Flibs.versions.toml&query=%24.versions.java&style=flat&logo=openjdk&logoColor=white&label=Java&color=ED8B00)
![Spring Boot](https://img.shields.io/badge/dynamic/toml?url=https%3A%2F%2Fraw.githubusercontent.com%2Ffafeichter%2FMoneyManager2%2Fmain%2Fgradle%2Flibs.versions.toml&query=%24.versions%5B%27spring-boot%27%5D&style=flat&logo=springboot&logoColor=white&label=Spring%20Boot&color=6DB33F)
![Angular](https://img.shields.io/github/package-json/dependency-version/fafeichter/MoneyManager2/@angular/core?filename=frontend/package.json&style=flat&logo=angular&logoColor=white&label=Angular&color=DD0031)
![TypeScript](https://img.shields.io/github/package-json/dependency-version/fafeichter/MoneyManager2/dev/typescript?filename=frontend/package.json&style=flat&logo=typescript&logoColor=white&label=TypeScript&color=3178C6)
![AdminLTE](https://img.shields.io/github/package-json/dependency-version/fafeichter/MoneyManager2/admin-lte?filename=frontend/package.json&style=flat&label=AdminLTE&color=007BFF)

[![Backend coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Ffafeichter.github.io%2FMoneyManager2%2Fbackend%2Fbadge.json&style=flat)](https://fafeichter.github.io/MoneyManager2/backend/)
[![Frontend coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Ffafeichter.github.io%2FMoneyManager2%2Ffrontend%2Fbadge.json&style=flat)](https://fafeichter.github.io/MoneyManager2/frontend/)

![Architecture](https://img.shields.io/badge/architecture-Layered-blueviolet?style=flat)
![Design](https://img.shields.io/badge/design-MVC-blue?style=flat)

[Intro](#money-manager-2) •
[Code Health](#-code-health) •
[Tech Stack](#-tech-stack) •
[Security](#-security) •
[License](#-license)

</div>

# Money-Manager 2

Web application for visualizing and evaluating turnovers from Raiffeisen "Mein ELBA" in charts.

I decided to open-source this project to enforce better security practices, such as keeping secrets out of the
repository.

![Dashboard](docs/dashboard-demo.png)
*Dashboard with sample data*

---

## 📈 Code Health

![CodeFlow](docs/codeflow/codeflow-card.svg)

---

## 🛠 Tech Stack

- **Backend:** Java / Spring Boot
- **Frontend:** Angular + AdminLTE
- **Database:** MySQL
- **Identity & Access Management:** Keycloak

---

## 🔒 Security

Please do not report security vulnerabilities through public GitHub issues. See the [`SECURITY.md`](SECURITY.md)
file for details on how to report them.

---

## 📄 License

This project is licensed under the terms of the open-source license included in the repository. See the [
`LICENSE`](/LICENSE) file for details.
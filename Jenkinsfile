pipeline {

    agent any

    stages {

        stage('Clone') {
            steps {
                echo 'Repository already checked out by Jenkins'
            }
        }

        stage('Build') {
            steps {
                sh 'chmod +x mvnw'
                sh './mvnw clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t employeeapi:latest .'
            }
        }

        stage('Deploy') {
            steps {
                sh 'docker stop employeeapi || true'
                sh 'docker rm employeeapi || true'
                sh 'docker run -d --name employeeapi -p 9092:9092 employeeapi:latest'
            }
        }

    }
}
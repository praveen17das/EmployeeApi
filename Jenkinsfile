pipeline {
    agent any

    environment {
        IMAGE_NAME = "praveen7820/employeeapi"
    }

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
                sh 'docker build -t $IMAGE_NAME:latest .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {

                    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'

                    retry(3) {
                        sh 'docker push $IMAGE_NAME:latest'
                    }

                    sh 'docker logout'
                }
            }
        }

        stage('Deploy') {
            steps {
                sh 'docker pull $IMAGE_NAME:latest'
                sh 'docker stop employeeapi || true'
                sh 'docker rm employeeapi || true'
                sh 'docker run -d --name employeeapi -p 9092:9092 $IMAGE_NAME:latest'
            }
        }
    }
}
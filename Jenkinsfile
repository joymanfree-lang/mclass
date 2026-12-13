pipeline {
    agent any   // 어떤 에이전트(실행 서버)에서든 실행 가능

    tools {
        maven 'maven 3.9.12' // Jenkins Tools에 등록한 이름과 정확히 일치해야 함
    }
    environment {
        DOCKER_IMAGE = "demo-app"   // ★ 이름 확인
        CONTAINER_NAME = "springboot-container"
        JAR_FILE_NAME = "app.jar"
        PORT = "8081"

        REMOTE_USER = "ec2-user"  // 원격(spring) 서버 사용자
        // REMOTE_HOST = "172.31.34.109"   // 원격(spring) 서버 프라이빗 IP 또는 탄력적 IP 
        REMOTE_HOST = "43.200.73.67"   // 원격(spring) 서버 프라이빗 IP 또는 탄력적 IP 

        REMOTE_DIR = "/home/ec2-user/deploy"    // spring 서버의 배포 경로
        SSH_CREDENTIALS_ID = "7e399300-8b4f-4938-9cda-53335217d169" // jenkins > settings > credential 에 확인
    }

    stages {
        stage('Git checkout') {
            steps {
                // Jenkins가 연결된 Git 저장소에서 최신 코드 체크아웃
                checkout scm
            } 
        }

        stage('Maven build') {
            steps {
                // 테스트는 건너뛰고 Maven 빌드
                sh 'mvn clean package -DskipTests'

            }
        }
        stage('Prepare jar file') {
            steps {
                // 빌드 결과물 demo-0.0.1-SNAPSHOT.jar를 app.jar라는 고정 이름으로 복사
                // 즉, jenkins 서버에서 /var/lib/jenkins/workspace/Deploy-Pipeline/app.jar 에 복사된다.
                sh 'cp target/demo-0.0.1-SNAPSHOT.jar ${JAR_FILE_NAME}'

            }
        }

        stage('copy to remote server(spring server)') {
            steps {
                sshagent (credentials: [env.SSH_CREDENTIALS_ID]) {
                    sh "ssh -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null ${REMOTE_USER}@${REMOTE_HOST} \"mkdir -p ${REMOTE_DIR}\""

                    sh "scp -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null ${JAR_FILE_NAME} Dockerfile ${REMOTE_USER}@${REMOTE_HOST}:${REMOTE_DIR}/"
                }
            }

        }

        stage('Remote Docker Build & Deploy') {
            steps {
                sshagent (credentials: [env.SSH_CREDENTIALS_ID]) {
                    ssh """
ssh -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null ${REMOTE_USER}@${REMOTE_HOST} << ENDSSH
    cd ${REMOTE_DIR} || exit 1
    docker rm -f ${CONTAINER_NAME} || true
    docker build -t ${DOCKER_IMAGE} .
    docker run -d --name ${CONTAINER_NAME} -p ${PORT}:${PORT} ${DOCKER_IMAGE}
ENDSSH
"""
                }
            }
        }
    }

}
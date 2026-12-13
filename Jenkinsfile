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
        // SSH_CREDENTIALS_ID = ""
    }

    stages {
        stage('Git checkout') {
            steps {
                // Jenkins가 연결된 Git 저장소에서 최신 코드 체크아웃
                checkout scm
            } 
        }
    }
}
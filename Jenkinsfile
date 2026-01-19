pipeline {
    agent any

    triggers {
        cron('*/5 * * * *') // Ejecuta cada 5 minutos
    }

    environment {
        GIT_REPO_URL = 'https://github.com/IShaloop/cron-jenkins-holamundo.git'
        DEPLOY_DIR = "${env.USERPROFILE}\\Deploy\\holamundo"
        JAVA_SRC = "src\\main\\java\\com\\usuario\\holamundo\\HolaMundo.java"
    }

    stages {
        stage('Descargar código desde GitHub') {
            steps {
                deleteDir()
                git url: "${env.GIT_REPO_URL}", branch: 'main'
                bat 'dir'
            }
        }

        stage('Compilar aplicación') {
            steps {
                bat 'if not exist bin mkdir bin'
                bat "javac -d bin ${env.JAVA_SRC}"
                bat 'dir bin'
            }
        }

        stage('Desplegar aplicación en Equipo Local') {
            steps {
                bat "if not exist \"${env.DEPLOY_DIR}\" mkdir \"${env.DEPLOY_DIR}\""
                bat "xcopy /E /I /Y bin \"${env.DEPLOY_DIR}\\bin\""
                dir("${env.DEPLOY_DIR}") {
                    bat "java -cp bin com.usuario.holamundo.HolaMundo"
                }
            }
        }
    }

    post {
        success { echo 'Pipeline ejecutado exitosamente.' }
        failure { echo 'Pipeline falló. Revisar logs de consola.' }
        always { echo 'Fin de ejecución—revisar evidencias.' }
    }
}

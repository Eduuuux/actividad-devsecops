pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Iniciando compilacion del codigo fuente...'
                sh '''
                    rm -rf out
                    mkdir -p out
                    javac -d out src/App.java test/AppTest.java
                '''
            }
        }

        stage('Test') {
            steps {
                echo 'Ejecutando pruebas unitarias...'
                sh 'java -cp out AppTest'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Desplegando aplicacion en entorno de prueba...'
                sh '''
                    rm -rf deploy_env
                    mkdir -p deploy_env
                    cp -r out/* deploy_env/
                    echo "=== Salida de la aplicacion en entorno de prueba ==="
                    java -cp deploy_env App
                '''
            }
        }
    }

    post {
        success {
            echo 'Pipeline CI/CD ejecutado exitosamente.'
        }
        failure {
            echo 'El pipeline fallo. Revisa el Console Output.'
        }
    }
}

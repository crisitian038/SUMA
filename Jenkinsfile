pipeline {
    agent any 

    stages {
        // Parar todos los servicios
        stage('Parando los servicios') {
            steps {
                sh '''
                docker compose -p sgu-volume down 
                '''
            }
        }
        
        // Eliminar las imágenes anteriores
        stage('Borrando imágenes antiguas') {
            steps {
                sh '''
                IMAGES=$(docker images --filter "label=com.docker.compose.project=adj-demo-c" -q)
                if [ -n "$IMAGES" ]; then
                    docker rmi $IMAGES
                else
                    echo "No hay imágenes para borrar"
                fi
                '''
            }
        }
        
        // Bajar actualizaciones del código
        stage('Actualizando código') {
            steps {
                checkout scm
            }
        }
        
        // Levantar y desplegar el proyecto
        stage('Construyendo y desplegando') {
            steps {
                sh '''
                docker compose up --build -d
                '''
            }
        }
    }
    
    post {
        success {
            echo 'Proceso ejecutado con éxito'
        }
        failure {
            echo 'Error al ejecutar el pipeline'
        }
        always {
            echo 'Fin del pipeline'
        }
    }
}
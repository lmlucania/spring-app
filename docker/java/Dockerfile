FROM eclipse-temurin:21

WORKDIR /var/www/html

# Mavenのバージョンを指定
ENV MAVEN_VERSION=3.9.12
ENV MAVEN_HOME=/opt/maven
ENV PATH="${MAVEN_HOME}/bin:${PATH}"

# Mavenをダウンロードしてインストール
RUN apt-get update && apt-get install -y curl
RUN curl -fsSL https://downloads.apache.org/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.tar.gz \
    | tar -xz -C /opt/ \
    && ln -s /opt/apache-maven-${MAVEN_VERSION} ${MAVEN_HOME} \
    && apt-get clean

# javaプロジェクトをコピーする
COPY ./backend /var/www/html/
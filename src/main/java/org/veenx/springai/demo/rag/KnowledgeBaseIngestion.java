package org.veenx.springai.demo.rag;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KnowledgeBaseIngestion {

    private static final Logger log = LoggerFactory.getLogger(KnowledgeBaseIngestion.class);

    private final VectorStore vectorStore;

    @Value("classpath:knowledge/return-policy.md")
    private Resource returnPolicy;

    @Value("classpath:knowledge/shipping-terms.md")
    private Resource shippingTerms;

    @Value("classpath:knowledge/espresso-machine-manual.md")
    private Resource espressoManual;

    public KnowledgeBaseIngestion(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void ingest() {
        List<Resource> documents = List.of(returnPolicy, shippingTerms, espressoManual);
        TokenTextSplitter splitter =  TokenTextSplitter.builder().build();

        for (Resource document : documents) {
            log.info("Ingesting {}", document.getFilename());
            TextReader reader = new TextReader(document);
            vectorStore.write(splitter.split(reader.read()));
        }

        log.info("Knowledge base ingestion complete");
    }
}

package com.deskapp.backend.user.infrastructure.lucene;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.Set;

import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.StoredField;
import org.apache.lucene.document.StringField;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexNotFoundException;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.index.Term;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.TermQuery;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.store.FSDirectory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class LuceneUserPhotoIndexService {

	private static final Logger log = LoggerFactory.getLogger(LuceneUserPhotoIndexService.class);

	private static final String INDEX_PATH = "lucene-index/users";

	public void index(LuceneUserPhotoDocument photoDocument) {

		try {

			FSDirectory directory = FSDirectory.open(Paths.get(INDEX_PATH));

			StandardAnalyzer analyzer = new StandardAnalyzer();

			IndexWriterConfig config = new IndexWriterConfig(analyzer);

			try (IndexWriter writer = new IndexWriter(directory, config)) {

				Document document = new Document();

				document.add(new StringField("userId", photoDocument.userId(), Field.Store.YES));

				document.add(new StoredField("photoPath", photoDocument.photoPath()));

				writer.updateDocument(new Term("userId", photoDocument.userId()), document);

				writer.commit();
			}

			log.info("User photo indexed successfully. UserId={}", photoDocument.userId());

		} catch (IOException ex) {

			log.error("Error indexing user photo. UserId={}", photoDocument.userId(), ex);

			throw new RuntimeException("Error indexing user photo", ex);
		}
	}

	public Optional<String> findPhotoPathByUserId(String userId) {

		try {

			Path indexPath = Paths.get(INDEX_PATH);

			Files.createDirectories(indexPath);

			FSDirectory directory = FSDirectory.open(indexPath);

			DirectoryReader reader = DirectoryReader.open(directory);

			IndexSearcher searcher = new IndexSearcher(reader);

			Query query = new TermQuery(new Term("userId", userId));

			TopDocs topDocs = searcher.search(query, 1);

			if (topDocs.scoreDocs.length == 0) {

				reader.close();

				log.warn("Photo not found in Lucene index. UserId={}", userId);

				return Optional.empty();
			}

			Set<String> fields = Set.of("photoPath");

			Document document = searcher.storedFields().document(topDocs.scoreDocs[0].doc, fields);

			String photoPath = document.get("photoPath");

			reader.close();

			log.info("Photo path found in Lucene index. UserId={}", userId);

			return Optional.ofNullable(photoPath);

		} catch (IndexNotFoundException ex) {

			log.warn("Lucene index does not exist yet. Returning empty result.");

			return Optional.empty();

		} catch (IOException ex) {

			log.error("Unexpected error while searching Lucene index. UserId={}", userId, ex);

			return Optional.empty();
		}
	}
}
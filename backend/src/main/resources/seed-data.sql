-- Sample data for the TinBrains entities.
-- Loaded automatically when the Spring profile 'dev' is active.
-- IDs are explicit so the relationships below are easy to follow.

INSERT INTO author (id, name, type, orcid, external_id, source, external_url) VALUES
  (1, 'Maya Chen', 'HUMAN', '0000-0002-1825-0097', 'author-mchen', 'sample-data', 'https://example.org/maya-chen'),
  (2, 'Luis Ferreira', 'HUMAN', '0000-0003-1415-9265', 'author-lferreira', 'sample-data', 'https://example.org/luis-ferreira'),
  (3, 'Open Knowledge Lab', 'ORGANIZATION', NULL, 'org-open-knowledge', 'sample-data', 'https://example.org/open-knowledge')
ON CONFLICT (id) DO NOTHING;

INSERT INTO author_alt_names (author_id, alt_name)
SELECT sample.author_id, sample.alt_name
FROM (VALUES (1, 'M. Chen'), (2, 'Luís Ferreira'), (3, 'OKL')) AS sample(author_id, alt_name)
WHERE NOT EXISTS (
  SELECT 1 FROM author_alt_names existing
  WHERE existing.author_id = sample.author_id AND existing.alt_name = sample.alt_name
);

INSERT INTO publication (id, title, type, issnl, publisher, description, homepage_url, is_open_access, external_id, source, external_url) VALUES
  (1, 'Journal of Software Systems', 'JOURNAL', '12345678', 'Example Academic Press', 'Sample journal for testing publication relationships.', 'https://example.org/jss', TRUE, 'pub-jss', 'sample-data', 'https://example.org/jss'),
  (2, 'International Conference on Open Data', 'CONFERENCE', NULL, 'Open Data Society', 'Sample conference publication.', 'https://example.org/od-conf', TRUE, 'pub-od-conf', 'sample-data', 'https://example.org/od-conf')
ON CONFLICT (id) DO NOTHING;

INSERT INTO publication_issns (publication_id, issn)
SELECT sample.publication_id, sample.issn
FROM (VALUES (1, '1234-5678'), (1, '8765-4321')) AS sample(publication_id, issn)
WHERE NOT EXISTS (
  SELECT 1 FROM publication_issns existing
  WHERE existing.publication_id = sample.publication_id AND existing.issn = sample.issn
);

INSERT INTO _subject (id, name, description, external_id, source, external_url) VALUES
  (1, 'Distributed systems', 'Systems whose components communicate over a network.', 'subject-distributed-systems', 'sample-data', NULL),
  (2, 'Open data', 'Data that can be freely accessed and reused.', 'subject-open-data', 'sample-data', NULL),
  (3, 'Database testing', 'Methods for testing database-backed applications.', 'subject-database-testing', 'sample-data', NULL)
ON CONFLICT (id) DO NOTHING;

INSERT INTO works (id, title, _abstract, description, publication_date, language, source, external_id, source_url, created_at, updated_at, work_type, publication_id, doi, isbn) VALUES
  (1, 'Designing Reliable Distributed Systems', 'An introduction to fault tolerance and consistency.', 'Sample journal article with author, publication, subject, file, and reference relationships.', TIMESTAMP '2024-03-15 00:00:00', 'en', 'sample-data', 'work-distributed-001', 'https://example.org/works/distributed-001', TIMESTAMP '2026-01-10 10:00:00', TIMESTAMP '2026-01-10 10:00:00', 'ARTICLE', 1, '10.5555/tinbrains.2024.001', NULL),
  (2, 'Open Data Pipelines in Practice', 'A practical account of publishing reusable research data.', 'Sample conference paper.', TIMESTAMP '2025-06-20 00:00:00', 'en', 'sample-data', 'work-open-data-002', 'https://example.org/works/open-data-002', TIMESTAMP '2026-01-11 10:00:00', TIMESTAMP '2026-01-11 10:00:00', 'CONFERENCE_PAPER', 2, '10.5555/tinbrains.2025.002', NULL),
  (3, 'Database Testing with H2', 'A short report on using an in-memory database for development and tests.', 'Sample report with an organization author and no publication.', TIMESTAMP '2025-09-01 00:00:00', 'en', 'sample-data', 'work-h2-report-003', 'https://example.org/works/h2-report-003', TIMESTAMP '2026-01-12 10:00:00', TIMESTAMP '2026-01-12 10:00:00', 'REPORT', NULL, NULL, NULL)
ON CONFLICT (id) DO NOTHING;

INSERT INTO work_authors (work_id, author_id) VALUES
  (1, 1),
  (1, 2),
  (2, 2),
  (2, 3),
  (3, 3)
ON CONFLICT DO NOTHING;

INSERT INTO work_subjects (work_id, subject_id) VALUES
  (1, 1),
  (1, 3),
  (2, 2),
  (3, 3)
ON CONFLICT DO NOTHING;

INSERT INTO work_file (id, title, file_url, file_format, mime_type, file_size, version, license, is_open_access, external_id, source, external_url, work_id) VALUES
  (1, 'Full text PDF', 'https://example.org/files/distributed-001.pdf', 'PDF', 'application/pdf', 845120, '1.0', 'CC-BY-4.0', TRUE, 'file-distributed-pdf', 'sample-data', NULL, 1),
  (2, 'Conference paper PDF', 'https://example.org/files/open-data-002.pdf', 'PDF', 'application/pdf', 612400, '1.0', 'CC-BY-4.0', TRUE, 'file-open-data-pdf', 'sample-data', NULL, 2),
  (3, 'Report HTML', 'https://example.org/files/h2-report-003', 'HTML', 'text/html', 24000, '1.0', 'CC-BY-4.0', TRUE, 'file-h2-report-html', 'sample-data', NULL, 3)
ON CONFLICT (id) DO NOTHING;

INSERT INTO work_reference (id, original_citation, doi, external_id, source, reference_order, cited_work_id, citing_work_id) VALUES
  (1, 'Lamport, L. (1978). Time, Clocks, and the Ordering of Events in a Distributed System.', '10.1145/359545.359563', 'ref-lamport-1978', 'sample-data', 1, NULL, 1),
  (2, 'Kleppmann, M. (2017). Designing Data-Intensive Applications.', NULL, 'ref-kleppmann-2017', 'sample-data', 2, NULL, 1),
  (3, 'Wilkinson, M. D. et al. (2016). The FAIR Guiding Principles for scientific data management and stewardship.', '10.1038/sdata.2016.18', 'ref-fair-2016', 'sample-data', 1, NULL, 2)
ON CONFLICT (id) DO NOTHING;

-- Keep PostgreSQL identity sequences ahead of the explicit sample IDs above.
SELECT setval(pg_get_serial_sequence('author', 'id'), (SELECT MAX(id) FROM author));
SELECT setval(pg_get_serial_sequence('publication', 'id'), (SELECT MAX(id) FROM publication));
SELECT setval(pg_get_serial_sequence('_subject', 'id'), (SELECT MAX(id) FROM _subject));
SELECT setval(pg_get_serial_sequence('works', 'id'), (SELECT MAX(id) FROM works));
SELECT setval(pg_get_serial_sequence('work_file', 'id'), (SELECT MAX(id) FROM work_file));
SELECT setval(pg_get_serial_sequence('work_reference', 'id'), (SELECT MAX(id) FROM work_reference));

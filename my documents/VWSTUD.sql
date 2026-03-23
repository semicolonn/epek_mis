create view studentListVW AS
SELECT students.codeNr, students.name,
students.f_name, students.DoB, students.TazkiraNr,
students.photo, students.remark, subjects.subject_name,
classes.class_type, documents.document_status 
FROM students INNER JOIN subjects ON students.subject_id_fk=subjects.ID
INNER JOIN classes ON students.class_id_fk=classes.id
INNER JOIN documents ON students.documents_status_id_fk= documents.id
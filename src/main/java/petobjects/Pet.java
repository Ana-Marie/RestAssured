package petobjects;

import java.util.List;

public class Pet {
  private long id;
  private Category category ;
  private String name;
  private List<String> photoUrls;
  private List<Tag> tags;
  private String status;

public Pet(long id, Category category, String name, List<String> photoUrls, List<Tag> tags, String status) {
	super();
	this.id = id;
	this.category = category;
	this.name = name;
	this.photoUrls = photoUrls;
	this.tags = tags;
	this.status = status;
}
public Pet() {
	super();
	
}

public String getStatus() {
	return this.status;
}
public void setStatus(String status) {
	this.status = status;
}
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Category getCategoria() {
	return category;
}
public void setCategoria(Category category) {
	this.category = category;
}
public List<Tag> getTags() {
	return tags;
}
public void setTags(List<Tag> tags) {
	this.tags = tags;
}
public List<String> getPhotoUrls() {
	return photoUrls;
}
public void setPhotoUrls(List<String> photoUrls) {
	this.photoUrls = photoUrls;
}
  
}

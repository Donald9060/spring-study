package org.example.service.impl;

import org.example.dao.ResourcesDao;
import org.example.service.ResourcesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResourcesServiceImpl implements ResourcesService {
  private ResourcesDao resourcesDao;

  @Autowired
  public void setResourcesDao(ResourcesDao resourcesDao) {
    this.resourcesDao = resourcesDao;
  }

  @Override
  public boolean openURL(String url, String password) {
    return resourcesDao.readResources(url, password);
  }
}

/**
 * Copyright 2026- Justin K. Belcher
 *
 * @author Justin K. Belcher <justin@jkb.studio>
 */

package jkb.lx.mypackage.plugin;

import heronarts.lx.LX;
import heronarts.lx.LXPlugin;
import heronarts.lx.studio.LXStudio;

import jkb.lx.mypackage.LOG;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@LXPlugin.Name("My Plugin")
public class MyPlugin implements LXStudio.Plugin {

  public MyPlugin(LX lx) {
    LOG.log("MyPlugin(LX) version: " + loadVersion());
  }

  @Override
  public void initialize(LX lx) {
  }

  @Override
  public void initializeUI(LXStudio lx, LXStudio.UI ui) {
  }

  @Override
  public void onUIReady(LXStudio lx, LXStudio.UI ui) {
  }

  @Override
  public void dispose() {
  }

  /**
   * Loads 'myPlugin.properties', after maven resource filtering has been applied.
   */
  private String loadVersion() {
    String version = "";
    Properties properties = new Properties();
    try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("myPlugin.properties")) {
      if (inputStream == null) {
        LOG.error("myPlugin.properties not found");
      } else {
        properties.load(inputStream);
        version = properties.getProperty("project.version");
      }
    } catch (IOException e) {
      LOG.error("Failed to load version information " + e);
    }
    return version;
  }
}

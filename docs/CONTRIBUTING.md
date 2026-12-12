# Contributing

## Developer Setup

To contribute, clone the repo down locally.

```terminaloutput
git clone https://github.com/bailey-f/scotland-wild.git 
```

Open the project in IntelliJ (or whichever Java-supporting IDE you use), this guide assumes you are using IntelliJ, if you are using a different IDE, use [Fabric Documentation page](https://docs.fabricmc.net/develop/getting-started/creating-a-project#setting-up) related to the IDE that you are using.

```terminaloutput
Main Menu (Alt+\) -> Open... -> scotland-wild
```

Gradle will download its own tooling, fetch dependencies, read this project's build scripts and talk to IntelliJ.

At this point, if you are cloning `main`, you should be able to run the `Minecraft Client` by making sure the Gradle Configuration is set to `Minecraft Client` and hitting the green run button (Shift+F10).

Gradle will launch Minecraft via `Fabric` with your built & compiled version of `scotland-wild` registered, at this point you should be able to play with the mod's current features.

## Git Flow

[New issue](https://github.com/bailey-f/scotland-wild/issues/new/choose),
*or* assign yourself to an [existing issue](https://github.com/bailey-f/scotland-wild/issues).

Set progress to `in progress` when starting, develop on feature branch, open pull request when ready to merge into `main`. 

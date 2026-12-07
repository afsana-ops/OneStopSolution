#!/bin/sh
set -eu
cd "$(dirname "$0")"
for test in SelfTest ProposalTest UpgradeTest CourseDemo GuiTest LifecycleGuiTest UpgradeGuiTest; do
 java -cp CampusAssist.jar "campusassist.$test"
done

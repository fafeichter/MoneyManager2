const git = require('git-rev-sync');
const { writeFileSync } = require('fs');

const buildInfo = {
  date: new Date(),
  branch: git.branch(),
  commit: git.short(),
  commitLong: git.long(),
  tag: git.tag(),
  isTagDirty: git.isTagDirty(),
};
const ts = 'export const buildInfo = ' + JSON.stringify(buildInfo, null, 2) + ';';

writeFileSync('src/environments/global/build.info.ts', ts);
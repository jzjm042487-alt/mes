import { Injectable } from '@angular/core';
import { of } from 'rxjs';
import { tap, switchMap } from 'rxjs/operators';
import { AppContext, BindingList, FrameContext } from '@farris/devkit';
import { CommandService, AttachmentService, FormLoadingService, FormErrorService } from '@farris/command-services';

@Injectable()
export class DGMOMGLHQYWGJTCardFrmControllerService {
  constructor(  private appContext: AppContext,
        private frameContext: FrameContext,
        private commandService: CommandService,
        private attachmentService: AttachmentService,
        private loadingService: FormLoadingService,
        private errorService: FormErrorService) { }
  /**
   * 上传图片
   * @remarks 
   * @returns 
   */
  uploadHeadImage() {
    const attachmentInfoFieldPath = '/momDrawFileUP';
    const rootDirId = 'default-root';
    const subDirName = this.frameContext.bindingData.getList().currentId;
    const fileType = '*.png; *.jpeg; *.jpg*';
    console.log(subDirName)
    if (subDirName) {
      return this.attachmentService.uploadAndUpdateRow(
        attachmentInfoFieldPath,
        rootDirId,
        subDirName,
        fileType
      ).pipe(
        tap(
          () => {
            this.loadingService.hide();
          },
          (error) => {
            this.loadingService.hide();
            this.errorService.exception("上传头像失败", error);
          }
        )
      );
    }
  }
}


import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/wtqdfkwh104/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x/placeHolder":"","TextBox/momJobNumber_1ab4c28b_a46p/placeHolder":"","pictureafter-tab-page":"整改后图片","pictureafter-component-ref":"","pictureafter-tab-toolbar":"","pictureafterAddButton":"新增","pictureafterRemoveButton":"删除","tabToolbarItem-6qwj":"上传","tabToolbarItem-s2s0":"预览","pictureafter-component":"","pictureafter-component-layout":"","dataGrid_pictureafter":"","DataGrid/dataGrid_pictureafter/lineNumberTitle":"","DataGrid/dataGrid_pictureafter/OperateEditButton":"编辑","DataGrid/dataGrid_pictureafter/OperateDeleteButton":"删除","DataGrid/dataGrid_pictureafter/OperateColumn":"操作","fileInfo_FileName_1e823603_enoq":"附件名称","GridField/fileInfo_FileName_1e823603_enoq/editor/fileInfo_FileName_1e823603_345j":"附件名称","GridField/fileInfo_FileName_1e823603_enoq/editor/TextBox/fileInfo_FileName_1e823603_345j/placeHolder":"","fileInfo_FileSize_1e823603_0y9q":"附件大小","GridField/fileInfo_FileSize_1e823603_0y9q/editor/fileInfo_FileSize_1e823603_1sd1":"附件大小","GridField/fileInfo_FileSize_1e823603_0y9q/editor/NumberSpinner/fileInfo_FileSize_1e823603_1sd1/placeHolder":"","fileInfo_FileCreateTime_1e823603_3aft":"附件上传时间","GridField/fileInfo_FileCreateTime_1e823603_3aft/editor/fileInfo_FileCreateTime_1e823603_e6pe":"附件上传时间","GridField/fileInfo_FileCreateTime_1e823603_3aft/editor/DateBox/fileInfo_FileCreateTime_1e823603_e6pe/placeHolder":"","TextBox/momConfirmUser_2f30e85a_wnia/placeHolder":"","tabToolbarItem-3257":"上传","tabToolbarItem-2aqb":"预览","TextBox/momChecker_d27b6b4f_3owl/placeHolder":"","picturebeforeAddButton":"新增","tab_toolbar_3729":"","tabToolbarItem-hpho":"上传","tabToolbarItem-2kqb":"预览","picturebeforeRemoveButton2":"删除","title":"问题清单反馈通用维护","momConfirmUser_2f30e85a_wnia":"车间确认人","LookupEdit/momConfirmUser_2f30e85a_wnia/placeHolder":"","LookupEdit/momConfirmUser_2f30e85a_wnia/dialogTitle":"","momConfirmTime_bff6c988_42d5":"确认时间","DateBox/momConfirmTime_bff6c988_42d5/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-approve":"提交审批","button-cancel-approve":"取消提交审批","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","picturebefore-tab-page":"整改前图片","picturebefore-component-ref":"","picturebefore-tab-toolbar":"","picturebeforeAddButton1":"新增","tabToolbarItem-3247":"上传","tabToolbarItem-6wg1":"预览","picturebeforeRemoveButton":"删除","tabpage_3729":"整改后图片","pictureafter-mf83-component-ref":"","picturebefore-tab-toolbar2":"","picturebeforeAddButton2":"新增","tabToolbarItem-hpho2":"上传","tabToolbarItem-3kqb":"预览","picturebeforeRemoveButto2":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momCodeNumber_a7eed045_5ee7":"质量问题编号","TextBox/momCodeNumber_a7eed045_5ee7/placeHolder":"","momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x":"责任部门","LookupEdit/momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x/placeHolder":"","LookupEdit/momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x/dialogTitle":"","momJobNumber_1ab4c28b_a46p":"工号","LookupEdit/momJobNumber_1ab4c28b_a46p/placeHolder":"","LookupEdit/momJobNumber_1ab4c28b_a46p/dialogTitle":"","momPartNumber_26ee2864_ju0j":"部件图号","TextBox/momPartNumber_26ee2864_ju0j/placeHolder":"","inspectionProcess_817b23a3_81t8":"检查工序","TextBox/inspectionProcess_817b23a3_81t8/placeHolder":"","momChecker_d27b6b4f_3owl":"检查员","LookupEdit/momChecker_d27b6b4f_3owl/placeHolder":"","LookupEdit/momChecker_d27b6b4f_3owl/dialogTitle":"","momCheckTime_04ba981a_f1zd":"检查时间","DateBox/momCheckTime_04ba981a_f1zd/placeHolder":"","problemDescription_18cc4040_w0gj":"问题描述","MultiTextBox/problemDescription_18cc4040_w0gj/placeHolder":"","rectificationMeasures_d98dafd2_7bbu":"整改措施","MultiTextBox/rectificationMeasures_d98dafd2_7bbu/placeHolder":"该内容只能通过审批流程维护!","handlingSituation_d1cd4124_vkw3":"处理情况","MultiTextBox/handlingSituation_d1cd4124_vkw3/placeHolder":"该内容只能通过审批流程维护!","picturebefore-component":"","picturebefore-component-layout":"","dataGrid_picturebefore":"","DataGrid/dataGrid_picturebefore/lineNumberTitle":"","DataGrid/dataGrid_picturebefore/OperateEditButton":"编辑","DataGrid/dataGrid_picturebefore/OperateDeleteButton":"删除","DataGrid/dataGrid_picturebefore/OperateColumn":"操作","fileInfo_FileName_81c1913f_b3t5":"附件名称","GridField/fileInfo_FileName_81c1913f_b3t5/editor/fileInfo_FileName_81c1913f_w37a":"附件名称","GridField/fileInfo_FileName_81c1913f_b3t5/editor/TextBox/fileInfo_FileName_81c1913f_w37a/placeHolder":"","fileInfo_FileSize_81c1913f_ki6h":"附件大小","GridField/fileInfo_FileSize_81c1913f_ki6h/editor/fileInfo_FileSize_81c1913f_5ccg":"附件大小","GridField/fileInfo_FileSize_81c1913f_ki6h/editor/NumberSpinner/fileInfo_FileSize_81c1913f_5ccg/placeHolder":"","fileInfo_FileCreateTime_81c1913f_wk13":"附件上传时间","GridField/fileInfo_FileCreateTime_81c1913f_wk13/editor/fileInfo_FileCreateTime_81c1913f_qn3g":"附件上传时间","GridField/fileInfo_FileCreateTime_81c1913f_wk13/editor/DateBox/fileInfo_FileCreateTime_81c1913f_qn3g/placeHolder":"","pictureafter-mf83-component":"","pictureafter-mf83-component-layout":"","pictureafter-mf83-dataGrid":"","DataGrid/pictureafter-mf83-dataGrid/lineNumberTitle":"","DataGrid/pictureafter-mf83-dataGrid/OperateEditButton":"编辑","DataGrid/pictureafter-mf83-dataGrid/OperateDeleteButton":"删除","DataGrid/pictureafter-mf83-dataGrid/OperateColumn":"操作","fileInfo_FileName_1e823603_lent":"附件名称","GridField/fileInfo_FileName_1e823603_lent/editor/fileInfo_FileName_1e823603_sg6m":"附件名称","GridField/fileInfo_FileName_1e823603_lent/editor/TextBox/fileInfo_FileName_1e823603_sg6m/placeHolder":"","fileInfo_FileSize_1e823603_wztd":"附件大小","GridField/fileInfo_FileSize_1e823603_wztd/editor/fileInfo_FileSize_1e823603_50nv":"附件大小","GridField/fileInfo_FileSize_1e823603_wztd/editor/NumberSpinner/fileInfo_FileSize_1e823603_50nv/placeHolder":"","fileInfo_FileCreateTime_1e823603_59bh":"附件上传时间","GridField/fileInfo_FileCreateTime_1e823603_59bh/editor/fileInfo_FileCreateTime_1e823603_s60x":"附件上传时间","GridField/fileInfo_FileCreateTime_1e823603_59bh/editor/DateBox/fileInfo_FileCreateTime_1e823603_s60x/placeHolder":""}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "wtqdfkwh104/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}

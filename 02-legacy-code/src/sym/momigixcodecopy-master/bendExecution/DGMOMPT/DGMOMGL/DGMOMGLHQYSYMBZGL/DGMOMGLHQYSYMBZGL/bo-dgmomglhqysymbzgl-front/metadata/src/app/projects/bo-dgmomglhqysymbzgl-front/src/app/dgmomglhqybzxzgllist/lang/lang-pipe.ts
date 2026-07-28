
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/dgmomglhqybzxzgllist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"externalcontainer_6811":"","editflag_96d9b4e9_gfry":"班组能否编辑","GridField/editflag_96d9b4e9_gfry/editor/editflag_96d9b4e9_9no5":"班组能否编辑","GridField/editflag_96d9b4e9_gfry/formatter/trueText":"是","GridField/editflag_96d9b4e9_gfry/formatter/falseText":"否","GridField/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp/editor/TextBox/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-ri03":"","Section/query-scheme-container-ri03/mainTitle":"","Section/query-scheme-container-ri03/subTitle":"","query-scheme-ri03":"默认筛选方案","QueryScheme/query-scheme-ri03/filterText":"筛选","QueryScheme/query-scheme-ri03/783f721d-2603-484c-a367-af5a59dbfac1":"班组名称","QueryScheme/query-scheme-ri03/783f721d-2603-484c-a367-af5a59dbfac1/placeHolder":"","QueryScheme/query-scheme-ri03/47b969f7-0d19-47e1-b3d6-60787c10b2a2":"小组名称","QueryScheme/query-scheme-ri03/47b969f7-0d19-47e1-b3d6-60787c10b2a2/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"班组小组管理列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-xlok":"关联用户","toolBarItem-wcpt":"默认小组","toolBarItem-rryu":"取消默认","HiddenContainer-form":"","helpId":"helpId","LookupEdit/helpId/placeHolder":"","LookupEdit/helpId/dialogTitle":"","page-main":"","data-grid-component-ref":"","externalcontainer_6549":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momGroupName_47b969f7_g3ns":"小组名称","GridField/momGroupName_47b969f7_g3ns/editor/momGroupName_47b969f7_brw3":"小组名称","GridField/momGroupName_47b969f7_g3ns/editor/TextBox/momGroupName_47b969f7_brw3/placeHolder":"","momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp":"班组名称","GridField/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp/editor/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k":"班组名称","GridField/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp/editor/LookupEdit/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k/placeHolder":"","GridField/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp/editor/LookupEdit/momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k/dialogTitle":"","momCreateEdit_CreatedBy_bd7d990d_x1zz":"创建人","GridField/momCreateEdit_CreatedBy_bd7d990d_x1zz/editor/momCreateEdit_CreatedBy_bd7d990d_nqk5":"创建人","GridField/momCreateEdit_CreatedBy_bd7d990d_x1zz/editor/TextBox/momCreateEdit_CreatedBy_bd7d990d_nqk5/placeHolder":"","momIsDefaultTeam_53efe74c_3vvd":"是否为默认小组","GridField/momIsDefaultTeam_53efe74c_3vvd/enumData/0":"否","GridField/momIsDefaultTeam_53efe74c_3vvd/enumData/1":"是","momCreateEdit_CreatedOn_bd7d990d_4etj":"创建时间","GridField/momCreateEdit_CreatedOn_bd7d990d_4etj/editor/momCreateEdit_CreatedOn_bd7d990d_d7bs":"创建时间","GridField/momCreateEdit_CreatedOn_bd7d990d_4etj/editor/DateBox/momCreateEdit_CreatedOn_bd7d990d_d7bs/placeHolder":"","momCreateEdit_LastChangedBy_bd7d990d_c7vk":"最后修改人","GridField/momCreateEdit_LastChangedBy_bd7d990d_c7vk/editor/momCreateEdit_LastChangedBy_bd7d990d_bc58":"最后修改人","GridField/momCreateEdit_LastChangedBy_bd7d990d_c7vk/editor/TextBox/momCreateEdit_LastChangedBy_bd7d990d_bc58/placeHolder":"","momCreateEdit_LastChangedOn_bd7d990d_mlok":"最后修改时间","GridField/momCreateEdit_LastChangedOn_bd7d990d_mlok/editor/momCreateEdit_LastChangedOn_bd7d990d_bbdn":"最后修改时间","GridField/momCreateEdit_LastChangedOn_bd7d990d_mlok/editor/DateBox/momCreateEdit_LastChangedOn_bd7d990d_bbdn/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqybzxzgllist/" + langCode + ".json";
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

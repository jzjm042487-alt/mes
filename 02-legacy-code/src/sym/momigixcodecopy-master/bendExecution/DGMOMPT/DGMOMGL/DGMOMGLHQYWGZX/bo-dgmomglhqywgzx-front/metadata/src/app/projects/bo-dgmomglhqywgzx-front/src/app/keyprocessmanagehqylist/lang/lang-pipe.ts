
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/keyprocessmanagehqylist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/05b526a1-f73b-4b75-8e6c-14986ea1fc27":"ID","QueryScheme/query-scheme-1/05b526a1-f73b-4b75-8e6c-14986ea1fc27/placeHolder":"","QueryScheme/query-scheme-1/a80bf06f-cc48-4350-9548-c82541c849cc":"工号","QueryScheme/query-scheme-1/a80bf06f-cc48-4350-9548-c82541c849cc/placeHolder":"","QueryScheme/query-scheme-1/54f551a3-3c79-4cb9-9910-c865bd1f69f7":"部件号","QueryScheme/query-scheme-1/54f551a3-3c79-4cb9-9910-c865bd1f69f7/placeHolder":"","QueryScheme/query-scheme-1/c2e1fdb3-c4df-4c4a-b847-a910d72e88fb":"零件号","QueryScheme/query-scheme-1/c2e1fdb3-c4df-4c4a-b847-a910d72e88fb/placeHolder":"","QueryScheme/query-scheme-1/fa127746-6e97-4c89-a009-339c08c5cc54":"流程号","QueryScheme/query-scheme-1/fa127746-6e97-4c89-a009-339c08c5cc54/placeHolder":"","QueryScheme/query-scheme-1/bc589e7c-8316-40ea-bc28-30961f391389":"工作中心","QueryScheme/query-scheme-1/bc589e7c-8316-40ea-bc28-30961f391389/placeHolder":"","QueryScheme/query-scheme-1/cc10869f-aaf0-43c0-b5a6-aa6ed381d91b":"规格","QueryScheme/query-scheme-1/cc10869f-aaf0-43c0-b5a6-aa6ed381d91b/placeHolder":"","QueryScheme/query-scheme-1/26e7adfa-c7aa-4329-aea6-c12c94da3bb6":"重量","QueryScheme/query-scheme-1/26e7adfa-c7aa-4329-aea6-c12c94da3bb6/placeHolder":"","QueryScheme/query-scheme-1/58e98b24-309e-47e8-9925-ad83e9b283af":"材质","QueryScheme/query-scheme-1/58e98b24-309e-47e8-9925-ad83e9b283af/placeHolder":"","QueryScheme/query-scheme-1/c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b":"长度","QueryScheme/query-scheme-1/c805dc3e-5f24-4bb3-8c95-c07bcd2d1f8b/placeHolder":"","QueryScheme/query-scheme-1/0385076e-bd97-4fe4-8182-2f7ddbaabbfe":"下料","QueryScheme/query-scheme-1/0385076e-bd97-4fe4-8182-2f7ddbaabbfe/placeHolder":"","QueryScheme/query-scheme-1/30b4502f-de97-48e1-a6c1-b59437dcb6e3":"坡口加工","QueryScheme/query-scheme-1/30b4502f-de97-48e1-a6c1-b59437dcb6e3/placeHolder":"","QueryScheme/query-scheme-1/31f8d50f-802a-4f51-9490-2b04a266337b":"拼焊","QueryScheme/query-scheme-1/31f8d50f-802a-4f51-9490-2b04a266337b/placeHolder":"","QueryScheme/query-scheme-1/e967a3b6-19ab-4350-8898-d53d3f2e4c55":"划孔线","QueryScheme/query-scheme-1/e967a3b6-19ab-4350-8898-d53d3f2e4c55/placeHolder":"","QueryScheme/query-scheme-1/f045f6da-87ac-47f7-98e7-adf8ab2a04c4":"钻镗孔","QueryScheme/query-scheme-1/f045f6da-87ac-47f7-98e7-adf8ab2a04c4/placeHolder":"","QueryScheme/query-scheme-1/a0173d08-ee06-43ad-977d-14574fce7cd7":"环焊","QueryScheme/query-scheme-1/a0173d08-ee06-43ad-977d-14574fce7cd7/placeHolder":"","QueryScheme/query-scheme-1/d0124f63-f371-45c9-a55c-dabd6c9cb499":"装耳板","QueryScheme/query-scheme-1/d0124f63-f371-45c9-a55c-dabd6c9cb499/placeHolder":"","QueryScheme/query-scheme-1/df93e5c0-eef5-4d84-be87-658785154382":"装大管","QueryScheme/query-scheme-1/df93e5c0-eef5-4d84-be87-658785154382/placeHolder":"","QueryScheme/query-scheme-1/0b977464-4f19-4225-8100-744dfdfcbcfe":"装小管","QueryScheme/query-scheme-1/0b977464-4f19-4225-8100-744dfdfcbcfe/placeHolder":"","QueryScheme/query-scheme-1/63419eec-86cd-4319-94d3-f08eeb80f00d":"装附件","QueryScheme/query-scheme-1/63419eec-86cd-4319-94d3-f08eeb80f00d/placeHolder":"","QueryScheme/query-scheme-1/225f6c9b-f1bc-43ca-869f-48313d23cb52":"装水压端盖","QueryScheme/query-scheme-1/225f6c9b-f1bc-43ca-869f-48313d23cb52/placeHolder":"","QueryScheme/query-scheme-1/429b9781-e1e4-4cfa-8fde-73d89d9866c6":"热处理","QueryScheme/query-scheme-1/429b9781-e1e4-4cfa-8fde-73d89d9866c6/placeHolder":"","QueryScheme/query-scheme-1/8a977938-5be2-4b88-96c5-81b0e6b845ea":"水压实验","QueryScheme/query-scheme-1/8a977938-5be2-4b88-96c5-81b0e6b845ea/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"关键工序管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","jobNumber_a80bf06f_x7ki":"工号","partDrawNumber_54f551a3_i3i8":"部件号","compdrawNumber_c2e1fdb3_iz5y":"零件号","processNumber_fa127746_19hr":"流程号","workCenter_bc589e7c_rtfe":"工作中心","specifications_cc10869f_q97i":"规格","weight_26e7adfa_z9m1":"重量","materialQuality_58e98b24_0mte":"材质","len_c805dc3e_ggcc":"长度","cuttingMaterials_0385076e_6dg4":"下料","bevelingProcessing_30b4502f_6c4y":"坡口加工","splicingWelding_31f8d50f_d1qf":"拼焊","drawHoleLines_e967a3b6_h8q1":"划孔线","drillBorHoles_f045f6da_fjt9":"钻镗孔","circumferentialWeld_a0173d08_qp9m":"环焊","installEarPlates_d0124f63_y6dz":"装耳板","installLargePipes_df93e5c0_ml2b":"装大管","installSmallPipes_0b977464_2a12":"装小管","installAccessories_63419eec_ql4x":"装附件","installWaterPressureCover_225f6c9b_n6wp":"装水压端盖","heatTreatment_429b9781_0a9d":"热处理","waterPressureTest_8a977938_oe1v":"水压实验","drawMarginLines_36f4db9f_u4b4":"画余量线"}};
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
          const versionKey = "keyprocessmanagehqylist/" + langCode + ".json";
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

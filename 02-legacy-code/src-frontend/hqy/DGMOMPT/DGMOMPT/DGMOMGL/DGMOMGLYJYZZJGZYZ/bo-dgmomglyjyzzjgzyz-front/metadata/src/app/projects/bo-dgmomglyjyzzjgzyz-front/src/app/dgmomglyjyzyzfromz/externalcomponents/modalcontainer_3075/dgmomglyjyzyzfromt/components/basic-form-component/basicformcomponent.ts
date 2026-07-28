
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZRepository } from '../../models/dgmomglyjyzzjgzyzrepository';
import { Modalcontainer3075dgmomglyjyzyzfromtLangService } from '../../lang/lang-pipe';

import { Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLYJYZYZFromT-z3u7-component_dgmomglyjyzyzfromt_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3075dgmomglyjyzyzfromtDGMOMGLYJYZZJGZYZRepository },
        Modalcontainer3075dgmomglyjyzyzfromtLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLYJYZYZFromT-z3u7-component_dgmomglyjyzyzfromt' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer3075dgmomglyjyzyzfromtBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x')
    momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer3075dgmomglyjyzyzfromtBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3075dgmomglyjyzyzfromtLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x', this.momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_3075_dgmomglyjyzyzfromt_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_3075_dgmomglyjyzyzfromt_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomFactoryNameMomFactoryNameMomFactoryName301bb8adfi1xDialogTitle = this.langService.transform("modalcontainer_3075_dgmomglyjyzyzfromt_LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x/dialogTitle", this.lang, "");
    momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x_PlaceHolder = this.langService.transform("modalcontainer_3075_dgmomglyjyzyzfromt_LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x/placeHolder", this.lang, "");
    momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1xQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momJobGroupCode_4f9e0ddc_w42k_PlaceHolder = this.langService.transform("modalcontainer_3075_dgmomglyjyzyzfromt_TextBox/momJobGroupCode_4f9e0ddc_w42k/placeHolder", this.lang, "");
    momJobGroupName_42353551_gla2_PlaceHolder = this.langService.transform("modalcontainer_3075_dgmomglyjyzyzfromt_TextBox/momJobGroupName_42353551_gla2/placeHolder", this.lang, "");
}
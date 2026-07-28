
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

import { Modalcontainer3135yjygsdgxcardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository } from '../../models/dgmomglyjygsdgxrepository';
import { Modalcontainer3135yjygsdgxcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer3135yjygsdgxcardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer3135yjygsdgxcardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'yjygsdgxcard-lopk-component_yjygsdgxcard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository },
        Modalcontainer3135yjygsdgxcardLangService,
        { provide: NAMESPACE, useValue: 'yjygsdgxcard-lopk-component_yjygsdgxcard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3135yjygsdgxcardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3135yjygsdgxcardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer3135yjygsdgxcardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer3135yjygsdgxcardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('workshop_Workshop_MomFactoryName_86ba7621_wew0')
    workshop_Workshop_MomFactoryName_86ba7621_wew0: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer3135yjygsdgxcardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3135yjygsdgxcardLangService,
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
        this.componentManagerService.appendControl('workshop_Workshop_MomFactoryName_86ba7621_wew0', this.workshop_Workshop_MomFactoryName_86ba7621_wew0);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_3135_yjygsdgxcard_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_3135_yjygsdgxcard_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditworkshopWorkshopMomFactoryName86ba7621wew0DialogTitle = this.langService.transform("modalcontainer_3135_yjygsdgxcard_LookupEdit/workshop_Workshop_MomFactoryName_86ba7621_wew0/dialogTitle", this.lang, "");
    workshop_Workshop_MomFactoryName_86ba7621_wew0_PlaceHolder = this.langService.transform("modalcontainer_3135_yjygsdgxcard_LookupEdit/workshop_Workshop_MomFactoryName_86ba7621_wew0/placeHolder", this.lang, "");
    workshop_Workshop_MomFactoryName_86ba7621_wew0QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momIsProBalance_5a81e906_scacEnumData = [
        {
            "name": this.langService.transform("modalcontainer_3135_yjygsdgxcard_EnumField/momIsProBalance_5a81e906_scac/enumData/0", this.lang, "否"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_3135_yjygsdgxcard_EnumField/momIsProBalance_5a81e906_scac/enumData/1", this.lang, "是"),
            "value": "1",
            "disabled": false
        }
    ];
    momIsProBalance_5a81e906_scac_PlaceHolder = this.langService.transform("modalcontainer_3135_yjygsdgxcard_EnumField/momIsProBalance_5a81e906_scac/placeHolder", this.lang, "");
    processesName_2e85594f_kau7_PlaceHolder = this.langService.transform("modalcontainer_3135_yjygsdgxcard_TextBox/processesName_2e85594f_kau7/placeHolder", this.lang, "");
}
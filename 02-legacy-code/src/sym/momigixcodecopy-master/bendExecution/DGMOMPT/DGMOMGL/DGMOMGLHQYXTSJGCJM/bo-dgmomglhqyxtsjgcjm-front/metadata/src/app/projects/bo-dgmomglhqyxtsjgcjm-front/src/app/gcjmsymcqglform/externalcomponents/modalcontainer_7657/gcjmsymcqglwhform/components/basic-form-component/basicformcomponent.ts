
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

import { Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLRepository } from '../../models/gcjmsymcqglrepository';
import { Modalcontainer7657gcjmsymcqglwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GCJMSYMCQGLWHForm-opr1-component_gcjmsymcqglwhform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLRepository },
        Modalcontainer7657gcjmsymcqglwhformLangService,
        { provide: NAMESPACE, useValue: 'GCJMSYMCQGLWHForm-opr1-component_gcjmsymcqglwhform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer7657gcjmsymcqglwhformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny')
    momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer7657gcjmsymcqglwhformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7657gcjmsymcqglwhformLangService,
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
        this.componentManagerService.appendControl('momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny', this.momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomAssociatedFactoryMomAssociatedFactoryMomFactoryName775254ccutnyDialogTitle = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_LookupEdit/momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny/dialogTitle", this.lang, "");
    momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny_PlaceHolder = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_LookupEdit/momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny/placeHolder", this.lang, "");
    momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utnyQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momPlantCode_58e91308_a6cb_PlaceHolder = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_TextBox/momPlantCode_58e91308_a6cb/placeHolder", this.lang, "");
    momPlantName_f65493a1_vdpr_PlaceHolder = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_TextBox/momPlantName_f65493a1_vdpr/placeHolder", this.lang, "");
    momPlantType_1046db30_y6th_PlaceHolder = this.langService.transform("modalcontainer_7657_gcjmsymcqglwhform_TextBox/momPlantType_1046db30_y6th/placeHolder", this.lang, "");
}